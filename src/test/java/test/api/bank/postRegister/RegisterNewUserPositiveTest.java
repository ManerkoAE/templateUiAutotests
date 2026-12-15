package test.api.bank.postRegister;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.support.BankWireMock;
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
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Story("Регистрация нового пользователя")
@Tag("api-tests")
@Tag("smoke")
class RegisterNewUserPositiveTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("register-success");

    @Tag("2")
    @Test
    @DisplayName("Регистрация нового пользователя → 200/201")
    void registerWithValidCredentials() {

        Response response = bankSteps.registerNewUser();

        Allure.step("Проверить регистрацию нового пользователя", () -> {
            assertThat(response.getStatusCode())
                    .withFailMessage("Введены некорректные данные. Ожидали %d, а получили %d", HTTP_OK, response.getStatusCode())
                    .isEqualTo(HTTP_OK);
        });
    }
}
