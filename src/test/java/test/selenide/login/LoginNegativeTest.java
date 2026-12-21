package test.selenide.login;

import common.selenide.pages.LoginPage;
import common.utils.TestData;
import config.ExpectedMessage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenide.BaseUiTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Login")
@Story("Ошибка входа при неверных credentials")
@Tag("selenide-tests")
@Tag("regress")
public class LoginNegativeTest extends BaseUiTest {

    @Tag("sn2.3")
    @Test
    @Description("Проверка сообщения об ошибке при неверном логине/пароле")
    @Severity(SeverityLevel.NORMAL)
    void loginWithInvalidCredentialsShowsError() {

        String wrongLogin = TestData.randomLogin();
        String wrongPassword = TestData.randomPassword();

        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.loginAs(wrongLogin, wrongPassword);
        Allure.step("Проверка авторизации пользователя", () -> {
            assertThat(loginPage.getLoginErrorText()).withFailMessage("Должно быть сообщение об ошибке").
                    isEqualTo(ExpectedMessage.WRONG_CREDENTIALS.text());
        });
    }
}
