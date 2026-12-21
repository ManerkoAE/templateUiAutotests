package test.selenide.login;

import common.selenide.pages.BankPage;
import common.selenide.pages.LoginPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenide.BaseAuthTest;

@Epic("Bank")
@Feature("Login")
@Story("Выход из системы")
@Tag("selenide-tests")
@Tag("smoke")
public class LogOutPositiveTest extends BaseAuthTest {

    @Tag("sn2.2")
    @Test
    @Description("Проверка успешного выхода авторизованного пользователя")
    @Severity(SeverityLevel.NORMAL)
    void userCanLogOut() {
        BankPage bankPage = new BankPage();
        bankPage.logout();

        LoginPage loginPage = new LoginPage();
        loginPage.waitUntilOpened();
    }
}
