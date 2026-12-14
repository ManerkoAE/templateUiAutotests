
package test.api.bank.getSearch;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.models.responses.bank.BankUser;
import common.api.support.BankWireMock;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import test.api.BaseApiTest;

import java.util.List;
import java.util.Map;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Search")
@Story("Проверка работы поиска клиентов банка")
@Tag("api-tests")
@Tag("smoke")
public class BankSearchApiTest extends BaseApiTest {

    private static final String USERNAME = "testuser";
    private static final int EXPECTED_USERS_COUNT = 8;

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("search-success");

    @Test
    @Tag("5.1")
    @DisplayName("GET /api/bank/search — проверка ответа через DTO")
    void searchWithDTO() {
        Response response = bankSteps.getSearchResults(USERNAME);
        checkStatusCode(response);

        List<BankUser> users = response.jsonPath().getList("", BankUser.class);

        checkUsersCount(users);
        checkUsersDataDTO(users);
    }

    @Step("Проверить данные пользователей через DTO")
    private void checkUsersDataDTO(List<BankUser> users) {
        SoftAssertions.assertSoftly(softly -> {
            users.forEach(user -> {
                String actualId = user.getId();
                String actualUserName = user.getUserName();
                String actualEmail = user.getEmail();
                String actualAccountNumber = user.getAccountNumber();

                softly.assertThat(actualId)
                        .withFailMessage("Поле Id пользователя - пустое. Ожидали: непустое значение, получили: '%s'",
                                actualId)
                        .isNotBlank();

                softly.assertThat(actualUserName)
                        .withFailMessage("Поле имени пользователя - пустое. Ожидали: непустое значение, получили: '%s'",
                                actualUserName)
                        .isNotBlank();

                softly.assertThat(actualEmail)
                        .withFailMessage("Неправильная почта. Ожидали: email, содержащий '@', получили: '%s'",
                                actualEmail)
                        .contains("@");

                softly.assertThat(actualAccountNumber)
                        .withFailMessage("Поле номера аккаунта - пустое. Ожидали: непустое значение, получили: '%s'",
                                actualAccountNumber)
                        .isNotBlank();
            });
        });
    }

    @Test
    @Tag("5.2")
    @DisplayName("GET /api/bank/search — проверка ответа через JsonPath")
    void searchWithJsonPath() {
        Response response = bankSteps.getSearchResults(USERNAME);
        checkStatusCode(response);

        List<Map<String, Object>> users = response.jsonPath().getList("");

        checkUsersCount(users);
        checkUsersDataJsonPath(users);
    }

    @Step("Проверить данные пользователей через JsonPath")
    private void checkUsersDataJsonPath(List<Map<String, Object>> users) {
        SoftAssertions.assertSoftly(softly -> {
            for (int i = 0; i < users.size(); i++) {
                Map<String, Object> user = users.get(i);

                String actualId = (String) user.get("id");
                String actualUsername = (String) user.get("username");
                String actualEmail = (String) user.get("email");
                String actualAccountNumber = (String) user.get("accountNumber");

                softly.assertThat(actualId)
                        .withFailMessage("Поле Id пользователя №%d - пустое. Ожидали: непустое значение, получили: '%s'",
                                i, actualId)
                        .isNotBlank();

                softly.assertThat(actualUsername)
                        .withFailMessage("Поле имени пользователя №%d - пустое. Ожидали: непустое значение, получили: '%s'",
                                i, actualUsername)
                        .isNotBlank();

                softly.assertThat(actualEmail)
                        .withFailMessage("Неправильная почта пользователя №%d. Ожидали: email, содержащий '@', получили: '%s'",
                                i, actualEmail)
                        .contains("@");

                softly.assertThat(actualAccountNumber)
                        .withFailMessage("Поле номера аккаунта пользователя №%d - пустое. Ожидали: непустое значение, получили: '%s'",
                                i, actualAccountNumber)
                        .isNotBlank();
            }
        });
    }

    @Test
    @Tag("5.3")
    @DisplayName("GET /api/bank/search — проверка ответа через JsonNode")
    void searchWithJsonNode() {
        Response response = bankSteps.getSearchResults(USERNAME);
        checkStatusCode(response);

        JsonNode root = response.as(JsonNode.class);
        checkUsersDataJsonNode(root);
    }

    @Step("Проверить данные пользователей через JsonNode")
    private void checkUsersDataJsonNode(JsonNode root) {
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(root.isArray())
                    .withFailMessage("Тело ответа должно быть в формате JSON-массива. Ожидали: ARRAY, получили: %s",
                            root.getNodeType())
                    .isTrue();

            if (!root.isArray()) {
                return;
            }

            softly.assertThat(root.size())
                    .withFailMessage("Некорректное количество пользователей. Ожидали: %d, получили: %d",
                            EXPECTED_USERS_COUNT, root.size())
                    .isEqualTo(EXPECTED_USERS_COUNT);

            for (JsonNode user : root) {
                String actualId = user.path("id").asText();
                String actualUsername = user.path("username").asText();
                String actualEmail = user.path("email").asText();
                String actualAccountNumber = user.path("accountNumber").asText();

                softly.assertThat(actualId)
                        .withFailMessage("Поле Id пользователя - пустое. Ожидали: непустое значение, получили: '%s'",
                                actualId)
                        .isNotBlank();

                softly.assertThat(actualUsername)
                        .withFailMessage("Поле имени пользователя - пустое. Ожидали: непустое значение, получили: '%s'",
                                actualUsername)
                        .isNotBlank();

                softly.assertThat(actualEmail)
                        .withFailMessage("Неправильная почта. Ожидали: email, содержащий '@', получили: '%s'",
                                actualEmail)
                        .contains("@");

                softly.assertThat(actualAccountNumber)
                        .withFailMessage("Поле номера аккаунта - пустое. Ожидали: непустое значение, получили: '%s'",
                                actualAccountNumber)
                        .isNotBlank();
            }
        });
    }

    @Step("Проверить HTTP статус ответа")
    private void checkStatusCode(Response response) {
        int expectedStatusCode = HTTP_OK;
        int actualStatusCode = response.getStatusCode();

        assertThat(actualStatusCode)
                .withFailMessage("Некорректный статус ответа. Ожидали: %d, получили: %d",
                        expectedStatusCode, actualStatusCode)
                .isEqualTo(expectedStatusCode);
    }

    @Step("Проверить количество пользователей")
    private void checkUsersCount(List<?> users) {
        int actualSize = users.size();

        assertThat(actualSize)
                .withFailMessage("Некорректное количество пользователей. Ожидали: %d, получили: %d",
                        EXPECTED_USERS_COUNT, actualSize)
                .isEqualTo(EXPECTED_USERS_COUNT);
    }
}
