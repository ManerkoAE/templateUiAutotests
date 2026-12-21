package test.selenide.registration;

import common.selenide.pages.BankPage;
import common.selenide.pages.LoginPage;
import common.selenide.pages.RegistrationPage;
import common.utils.TestData;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenide.BaseUiTest;

@Epic("Bank")
@Feature("Registration")
@Story("Успешная регистрация нового пользователя")
@Tag("selenide-tests")
@Tag("smoke")
public class RegistrationPositiveTest extends BaseUiTest {

    @Tag("sn1.1")
    @Test
    @Description("Проверка регистрации валидными данными")
    @Severity(SeverityLevel.NORMAL)
    void userCanRegisterWithValidCredentials() {

        String firstName = TestData.randomFirstName();
        String lastName = TestData.randomLastName();
        String email = TestData.randomEmail();
        String newLogin = TestData.randomLogin();
        String newPassword = TestData.randomPassword();
        String confirmNewPassword = TestData.confirmRandomPassword();

        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.clickOnRegistrationButton();

        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.waitUntilOpened();
        registrationPage.registerNewUser(firstName, lastName, email,
                newLogin, newPassword, confirmNewPassword);

        BankPage bankPage = new BankPage();
        bankPage.waitUntilOpened();

        bankPage.shouldHaveLoggedInUser(email);
    }
}
