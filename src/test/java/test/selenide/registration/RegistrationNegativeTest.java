package test.selenide.registration;

import common.selenide.pages.LoginPage;
import common.selenide.pages.RegistrationPage;
import common.utils.TestData;
import config.ExpectedMessage;
import config.TestConfig;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenide.BaseUiTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Registration")
@Story("Ошибка регистрации при занятом логине")
@Tag("selenide-tests")
@Tag("regress")

public class RegistrationNegativeTest extends BaseUiTest {

    @Tag("sn1.2")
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

        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.clickOnRegistrationButton();

        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.waitUntilOpened();

        registrationPage.registerNewUser(firstName, lastName, email, wrongLogin, newPassword, confirmNewPassword);
        Allure.step("Проверка, занят ли логин пользователя", () -> {
            assertThat(registrationPage.getRegistrationErrorText()).isEqualTo(ExpectedMessage.USERNAME_ALREADY_TAKEN.text());
        });
    }
}
