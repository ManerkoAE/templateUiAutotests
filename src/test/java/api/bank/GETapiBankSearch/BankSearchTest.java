package api.bank.GETapiBankSearch;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.support.BankWireMock;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.extension.RegisterExtension;
import common.api.models.responses.bank.BankUser;
import common.api.steps.BankSteps;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static java.net.HttpURLConnection.*;

@Epic("Bank")
@Feature("Search")
@Story("Проверка работы поиска клиентов банка")
@Tag("smoke")
public class BankSearchTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("search-success");

    @Tag("5")
    @Test
    @DisplayName("GET /api/bank/search — возвращает список пользователей")
    void search() {

        Response response = BankSteps.getSearchResults("testuser");

        SoftAssertions.assertSoftly(softly -> {
            Allure.step("Проверить возвращение списка пользователей", () -> {
                softly.assertThat(response.getStatusCode())
                        .withFailMessage("Пользователь не найден. Ожидали %d, а получили %d", response.getStatusCode(), HTTP_NOT_FOUND)
                        .isEqualTo(HTTP_OK);
            });

            List<BankUser> users = response.jsonPath().getList("", BankUser.class);
            Allure.step("Проверить отображение данных пользователя", () -> {
                int expectedUserListSize = 8;
                softly.assertThat(users)
                        .withFailMessage("Некорректное отображение. Ожидали %d", expectedUserListSize, users.size())
                        .hasSize(expectedUserListSize);
                users.forEach(user -> {
                    softly.assertThat(user.getId())
                            .withFailMessage("Неправильный Id пользователя")
                            .isNotBlank();
                    softly.assertThat(user.getUserName())
                            .withFailMessage("Некорректно введенные данные")
                            .isNotBlank();
                    softly.assertThat(user.getEmail())
                            .withFailMessage("Неправильная почта")
                            .contains("@");
                    softly.assertThat(user.getAccountNumber())
                            .withFailMessage("Неверный номер аккаунта")
                            .isNotBlank();
                });
                JsonNode root = response.as(JsonNode.class);
                softly.assertThat(root.isArray())
                        .withFailMessage("Тело ответа должно быть в формате JSON, но на самом деле: %s", root.getNodeType())
                        .isTrue();
                softly.assertThat(root.get(0).has("createdAt"))
                        .withFailMessage("Первый элемент ответа должен содержать поле 'createdAt', а на самом деле: %s", root.get(0))
                        .isTrue();
            });
        });
    }
}
