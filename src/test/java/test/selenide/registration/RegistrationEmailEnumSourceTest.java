package test.selenide.registration;

import common.selenide.pages.LoginPage;
import common.selenide.pages.RegistrationPage;
import common.utils.TestData;
import config.InvalidEmail;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import test.selenide.BaseUiTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Registration")
@Story("Проверка ввода некорректного формата почты")
@Tag("selenide-tests")
@Tag("regress")
public class RegistrationEmailEnumSourceTest extends BaseUiTest {

    private static String emailFor(InvalidEmail type) {
        return switch (type) {
            case NO_AT_SYMBOL -> "userdomain.com";
            case NO_DOMAIN -> "user@";
            case DOUBLE_AT -> "user@@domain.com";
            case SPACE_INSIDE -> "user name@domain.com";
        };
    }

    @Tag("sn1.3")
    @ParameterizedTest(name = "Негативный тест: Неверный формат email {0}")
    @Description("Проверка, что при вводе email с неверным форматом показывается сообщение об ошибке")
    @Severity(SeverityLevel.NORMAL)
    @Story("Регистрация → Неправильный формат email")
    @EnumSource(InvalidEmail.class)
    void registrationShouldFailForInvalidEmailFormat(InvalidEmail errorType) {

        String email = emailFor(errorType);

        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.clickOnRegistrationButton();

        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.waitUntilOpened();

        registrationPage.registerNewUser(
                TestData.randomFirstName(),
                TestData.randomLastName(),
                email,
                "user_" + System.nanoTime(),
                TestData.randomPassword(),
                TestData.confirmRandomPassword());

        Allure.step("Проверить HTML5-валидацию email", () -> {
            assertThat(registrationPage.isEmailInvalidByHtml5())
                    .as("Email %s должен быть невалидным", email)
                    .isTrue();

            assertThat(registrationPage.getEmailValidationMessage())
                    .isNotBlank();
        });

        assertThat(registrationPage.getRegistrationErrorText()).isNotBlank();

    }
}
