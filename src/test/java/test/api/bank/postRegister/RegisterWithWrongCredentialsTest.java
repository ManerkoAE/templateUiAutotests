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

import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("User")
@Story("Проверка ввода некорректных(существующих) данных при регистрации")
@Tag("api-tests")
@Tag("smoke")
public class RegisterWithWrongCredentialsTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("register-bad-request");

    @Tag("8")
    @Test
    @DisplayName("Негативный: {0} → 400/401 -> Имя пользователя занято")
    void registerWithInValidCredentials() {

        Response response = bankSteps.registerWithWrongCredentials();

        Allure.step("Проверить валидность ввода данных нового пользователя", () -> {
            assertThat(response.getStatusCode())
                    .withFailMessage("Некорректно введены данные. Пользователь с такими данными уже существует. Ожидали %d, а получили %d", response.getStatusCode(), HTTP_OK)
                    .isEqualTo(HTTP_BAD_REQUEST);
        });

    }
}
