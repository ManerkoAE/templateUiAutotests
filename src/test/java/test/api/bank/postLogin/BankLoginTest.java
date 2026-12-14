package test.api.bank.postLogin;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import common.api.models.responses.bank.BankUser;
import common.api.support.BankWireMock;
import config.TestConfig;
import io.qameta.allure.*;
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
@Tag("api-tests")
@Tag("smoke")
@Story("Проверка авторизации пользователя и корректности отображенния его данных")
class BankLoginTest extends BaseApiTest {

    @RegisterExtension
    static WireMockExtension wm = BankWireMock.stub("login-success");

    private final String username = TestConfig.INSTANCE.bankLogin();
    private final String password = TestConfig.INSTANCE.bankPassword();
    private final BankUser expected = BankUser.builder()
            .id("test-user-id")
            .userName("testuser")
            .firstName("Test")
            .lastName("User")
            .email("test@qabank.com")
            .balance(1000000.0)
            .accountNumber("220012345678")
            .build();

    @Tag("3")
    @Test
    @DisplayName("Логин в банк возвращает 200 OK")
    void loginReturns200() {
        Response response = bankSteps.login(username, password);
        BankUser bankUser = response.as(BankUser.class);
        Allure.step("Проверить успешную авторизацию пользователя", () -> {
            assertThat(response.getStatusCode())
                    .withFailMessage("Данные пользователя не валидные. Ожидали %d, получили %d", HTTP_OK, response.getStatusCode())
                    .isEqualTo(HTTP_OK);
        });
        assertBankUser(bankUser, expected);
    }

    @Step("Проверить корректное отображение всех данных пользователя")
    private void assertBankUser(BankUser actual, BankUser expected) {
        assertThat(actual)
                .as("Данные пользователя не совпадают.")
                .usingRecursiveComparison()
                .ignoringFields("createdAt")
                .isEqualTo(expected);
    }
}
