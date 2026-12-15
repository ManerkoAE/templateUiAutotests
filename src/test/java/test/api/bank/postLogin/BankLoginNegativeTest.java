package test.api.bank.postLogin;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.support.BankWireMock;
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

import static java.net.HttpURLConnection.HTTP_OK;
import static java.net.HttpURLConnection.HTTP_UNAUTHORIZED;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Tag("api-tests")
@Tag("smoke")
@Story("Пользователь не авторизован")
class BankLoginNegativeTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("login-unautorized");

    @Tag("9")
    @Test
    @DisplayName("Логин в банк возвращает 401")
    void loginReturns401() {
        String username = TestConfig.INSTANCE.bankWrongLogin();
        String password = TestConfig.INSTANCE.bankWrongPassword();
        Response response = bankSteps.login(username, password);

        Allure.step("Проверить, авторизован ли пользователь", () -> {
            assertThat(response.getStatusCode())
                    .withFailMessage("Пользователь не авторизован. Ожидали %d, а получили %d", HTTP_OK, response.getStatusCode())
                    .isEqualTo(HTTP_UNAUTHORIZED);
        });
    }
}
