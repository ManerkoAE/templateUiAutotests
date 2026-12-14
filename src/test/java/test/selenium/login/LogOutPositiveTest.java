package test.selenium.login;

import common.selenium.pages.BankPage;
import common.selenium.pages.LoginPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenium.BaseAuthTest;
@Epic("Bank")
@Feature("Login")
@Story("Выход из системы")
@Tag("selenium-tests")
@Tag("smoke")
public class LogOutPositiveTest extends BaseAuthTest {

    @Tag("s2.2")
    @Test
    @Description("Проверка успешного выхода авторизованного пользователя")
    @Severity(SeverityLevel.NORMAL)
    void userCanLogOut() {
        BankPage bankPage = new BankPage(driver);
        bankPage.logout();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitUntilOpened();
    }
}
