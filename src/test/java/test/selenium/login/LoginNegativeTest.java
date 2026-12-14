package test.selenium.login;

import common.selenium.pages.LoginPage;
import common.utils.TestData;
import config.ExpectedMessage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenium.BaseUiTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Login")
@Story("Ошибка входа при неверных credentials")
@Tag("selenium-tests")
@Tag("regress")
public class LoginNegativeTest extends BaseUiTest {

    @Tag("s2.3")
    @Test
    @Description("Проверка сообщения об ошибке при неверном логине/пароле")
    @Severity(SeverityLevel.NORMAL)
    void loginWithInvalidCredentialsShowsError() {

        String wrongLogin = TestData.randomLogin();
        String wrongPassword = TestData.randomPassword();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.loginAs(wrongLogin, wrongPassword);
        Allure.step("Проверка авторизации пользователя", () -> {
            assertThat(loginPage.getLoginErrorText()).withFailMessage("Должно быть сообщение об ошибке").
                    isEqualTo(ExpectedMessage.WRONG_CREDENTIALS.text());
        });
    }
}
