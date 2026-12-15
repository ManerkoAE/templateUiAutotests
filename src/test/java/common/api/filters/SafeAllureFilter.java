package common.api.filters;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.qameta.allure.Allure;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public final class SafeAllureFilter implements Filter {

    private static final String MASK = "* * *";
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static final Set<String> SENSITIVE_HEADERS = Set.of(
            "authorization",
            "proxy-authorization",
            "cookie",
            "set-cookie",
            "x-api-key"
    );

    private static final Set<String> SENSITIVE_FIELDS = Set.of(
            "password",
            "passwd",
            "token",
            "access_token",
            "refresh_token",
            "secret",
            "client_secret",
            "api_key",
            "apikey",
            "authorization",
            "email",
            "phone",
            "card_number"
    );

    private static final Pattern BEARER_PATTERN =
            Pattern.compile("(?i)(Bearer\\s+)[^\\s,;]+");

    @Override
    public Response filter(
            FilterableRequestSpecification request,
            FilterableResponseSpecification responseSpecification,
            FilterContext context) {

        Response response;

        try {
            response = context.next(request, responseSpecification);
        } catch (Exception exception) {
            attachSafely("Запрос", buildRequestDetails(request));
            attachSafely("Ошибка запроса", safeException(exception));
            throw exception;
        }

        attachSafely("Запрос", buildRequestDetails(request));
        attachSafely("Ответ", buildResponseDetails(response));

        return response;
    }

    private String buildRequestDetails(FilterableRequestSpecification request) {
        Object requestBody = request.getBody();

        String body = requestBody == null
                ? "[тело отсутствует]"
                : maskBody(requestBody.toString());

        return """
                Метод: %s
                URI: %s
                Заголовки:
                %s

                Тело:
                %s
                """.formatted(
                request.getMethod(),
                maskUrl(request.getURI()),
                maskHeaders(request.getHeaders()),
                body
        );
    }

    private String buildResponseDetails(Response response) {
        String body;

        try {
            String contentType = response.getContentType();

            if (contentType != null && contentType.toLowerCase(Locale.ROOT).contains("json")) {
                body = maskBody(response.getBody().asString());
            } else {
                body = "[тело не приложено: формат не JSON]";
            }
        } catch (Exception exception) {
            body = "[тело скрыто: не удалось безопасно обработать]";
        }

        return """
                Статус: %s
                Время ответа: %s ms
                Заголовки:
                %s

                Тело:
                %s
                """.formatted(
                response.statusLine(),
                response.time(),
                maskHeaders(response.getHeaders()),
                body
        );
    }

    private String maskHeaders(Headers headers) {
        return headers.asList().stream()
                .map(this::maskHeader)
                .collect(Collectors.joining(System.lineSeparator()));
    }

    private String maskHeader(Header header) {
        String name = header.getName();
        String normalizedName = name.toLowerCase(Locale.ROOT);

        String value = SENSITIVE_HEADERS.contains(normalizedName)
                ? MASK
                : maskInlineSecrets(header.getValue());

        return name + ": " + value;
    }

    private String maskUrl(String uri) {
        int queryIndex = uri.indexOf('?');

        if (queryIndex < 0) {
            return uri;
        }

        return uri.substring(0, queryIndex) + "?[параметры скрыты]";
    }

    private String maskBody(String body) {
        if (body == null || body.isBlank()) {
            return "[пустое тело]";
        }

        try {
            JsonNode root = OBJECT_MAPPER.readTree(body);
            maskJsonNode(root);
            return OBJECT_MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(root);
        } catch (Exception ignored) {
            return "[тело скрыто: формат не удалось безопасно обработать]";
        }
    }

    private void maskJsonNode(JsonNode node) {
        if (node == null) {
            return;
        }

        if (node.isObject()) {
            ObjectNode objectNode = (ObjectNode) node;

            objectNode.fieldNames().forEachRemaining(fieldName -> {
                if (isSensitiveField(fieldName)) {
                    objectNode.put(fieldName, MASK);
                } else {
                    maskJsonNode(objectNode.get(fieldName));
                }
            });
        } else if (node.isArray()) {
            node.forEach(this::maskJsonNode);
        }
    }

    private boolean isSensitiveField(String fieldName) {
        String normalizedName = fieldName.toLowerCase(Locale.ROOT);

        return SENSITIVE_FIELDS.contains(normalizedName)
                || normalizedName.endsWith("_token")
                || normalizedName.endsWith("_password")
                || normalizedName.endsWith("_secret");
    }

    private String maskInlineSecrets(String value) {
        return BEARER_PATTERN.matcher(value).replaceAll("$1" + MASK);
    }

    private String safeException(Exception exception) {
        return "Тип исключения: " + exception.getClass().getName();
    }

    private void attachSafely(String name, String content) {
        try {
            Allure.addAttachment(name, "text/plain", content, "txt");
        } catch (Exception ignored) {
        }
    }
}
