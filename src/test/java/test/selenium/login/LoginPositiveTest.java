package test.selenium.login;

import common.selenium.pages.BankPage;
import common.selenium.pages.LoginPage;
import config.TestConfig;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenium.BaseUiTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Login")
@Story("Успешный вход в систему")
@Tag("selenium-tests")
@Tag("smoke")

public class LoginPositiveTest extends BaseUiTest {

    @Tag("s2.1")
    @Test
    @Description("Проверка входа валидными credentials")
    @Severity(SeverityLevel.NORMAL)
    void userCanLoginWithValidCredentials() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        String login = TestConfig.INSTANCE.bankLogin();
        String password = TestConfig.INSTANCE.bankPassword();
        loginPage.loginAs(login, password);

        BankPage bankPage = new BankPage(driver);
        bankPage.waitUntilOpened();

        Allure.step("Проверка авторизации пользователя", () -> {
            assertThat(bankPage.isUserLoggedIn(TestConfig.INSTANCE.bankEmail()))
                    .withFailMessage("Пользователь %s не авторизован", login)
                    .isTrue();
        });
    }
}
