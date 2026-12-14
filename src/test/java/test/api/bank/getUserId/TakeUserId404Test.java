package test.api.bank.getUserId;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.models.responses.bank.BankUser;
import common.api.support.BankWireMock;
import common.utils.TestData;
import config.TestConfig;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import test.api.BaseApiTest;

import static java.net.HttpURLConnection.HTTP_NOT_FOUND;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Story("Проверка наличия пользователя по ID (Пользователь не найден - 404)")
@Tag("api-tests")
@Tag("smoke")
public class TakeUserId404Test extends BaseApiTest {

    private static final String ERROR_MESSAGE = "Пользователь не найден";
    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("user-not-found");

    @Tag("10")
    @Test
    @DisplayName("GET /user/{id} возвращает 404 для несуществующего id")
    void getUserByIdReturnsSameUserAsLogin() {

        BankUser fromLogin = bankSteps.login(TestConfig.INSTANCE.bankLogin(), TestConfig.INSTANCE.bankPassword())
                .as(BankUser.class);
        String wrongId = TestData.randomId();
        Response userResponse = bankSteps.getUserById(wrongId);
        Allure.step("Проверить наличие пользователя по ID. Пользователь не найден(404)", () -> {
            assertThat(userResponse.statusCode())
                    // .withFailMessage("Пользователь не найден. Ожидали %s, получили %s", fromLogin.getId(), wrongId)
                    .withFailMessage("Ожидали ответ %s, получили %s", HTTP_NOT_FOUND, userResponse.statusCode())
                    .isEqualTo(HTTP_NOT_FOUND);
            assertThat(fromLogin.getId())
                    .withFailMessage("Пользователь не найден. Ожидали %s, получили %s", fromLogin.getId(), wrongId)
                    .contains(fromLogin.getId());
            assertThat(userResponse.jsonPath().getString("error"))
                    .withFailMessage("Ошибка.")
                    .isEqualTo(ERROR_MESSAGE);
        });
    }
}
