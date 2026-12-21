package test.selenide.login;

import common.selenide.pages.BankPage;
import common.selenide.pages.LoginPage;
import config.TestConfig;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenide.BaseUiTest;

@Epic("Bank")
@Feature("Login")
@Story("Успешный вход в систему")
@Tag("selenide-tests")
@Tag("smoke")

public class LoginPositiveTest extends BaseUiTest {

    @Tag("sn2.1")
    @Test
    @Description("Проверка входа валидными credentials")
    @Severity(SeverityLevel.NORMAL)
    void userCanLoginWithValidCredentials() {

        LoginPage loginPage = new LoginPage();
        loginPage.open();

        String login = TestConfig.INSTANCE.bankLogin();
        String password = TestConfig.INSTANCE.bankPassword();
        loginPage.loginAs(login, password);

        BankPage bankPage = new BankPage();
        bankPage.waitUntilOpened();

        bankPage.shouldHaveLoggedInUser(TestConfig.INSTANCE.bankEmail());
    }
}
