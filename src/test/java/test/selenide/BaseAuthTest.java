package test.selenide;

import common.selenide.pages.BankPage;
import common.selenide.pages.LoginPage;
import config.TestConfig;
import org.junit.jupiter.api.BeforeEach;

public class BaseAuthTest extends BaseUiTest {
    @BeforeEach
    public void authorizeUser() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.loginAs(TestConfig.INSTANCE.bankLogin(), TestConfig.INSTANCE.bankPassword());

        new BankPage().waitUntilOpened();
    }
}
