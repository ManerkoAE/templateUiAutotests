package test.selenium.registration;

import common.selenium.pages.LoginPage;
import common.selenium.pages.RegistrationPage;
import common.utils.TestData;
import config.ExpectedMessage;
import config.TestConfig;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenium.BaseUiTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Registration")
@Story("Ошибка регистрации при занятом логине")
@Tag("selenium-tests")
@Tag("regress")

public class RegistrationNegativeTest extends BaseUiTest {

    @Tag("s1.2")
    @Test
    @Description("Проверка сообщения об ошибке при попытке зарегистрировать существующий логин")
    @Severity(SeverityLevel.NORMAL)
    void registrationWithInvalidCredentialsShowsError() {

        String firstName = TestData.randomFirstName();
        String lastName = TestData.randomLastName();
        String email = TestData.randomEmail();
        String wrongLogin = TestConfig.INSTANCE.bankLogin();
        String newPassword = TestData.randomPassword();
        String confirmNewPassword = TestData.confirmRandomPassword();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.clickOnRegistrationButton();

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.waitUntilOpened();

        registrationPage.registerNewUser(firstName, lastName, email, wrongLogin, newPassword, confirmNewPassword);
        Allure.step("Проверка, занят ли логин пользователя", () -> {
            assertThat(registrationPage.getRegistrationErrorText()).isEqualTo(ExpectedMessage.USERNAME_ALREADY_TAKEN.text());
        });
    }
}
