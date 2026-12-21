package test.selenide.registration;

import common.selenide.pages.BankPage;
import common.selenide.pages.LoginPage;
import common.selenide.pages.RegistrationPage;
import common.utils.TestData;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import test.selenide.BaseUiTest;

import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Registration")
@Story("Проверка валидации почты по домену")
@Tag("selenide-tests")
@Tag("regress")
public class RegistrationDomainValueSourceTest extends BaseUiTest {

    @Tag("sn1.4")
    @ParameterizedTest(name = "Позитивный тест: Регистрация с доменом {0} завершается успешно")
    @Description("Проверка, что при использовании валидного email (разных доменов) регистрация завершается без ошибок")
    @Severity(SeverityLevel.NORMAL)
    @Story("Регистрация → Валидный email")
    @ValueSource(strings = {
            "mail.ru",
            "gmail.com",
            "yandex.ru",
            "rambler.ru",
            "outlook.com"
    })
    void registrationWithValidDomainShouldSucceed(String domain) {

        String firstName = TestData.randomFirstName();
        String lastName = TestData.randomLastName();

        String email = TestData.toAsciiLatin(firstName).toLowerCase(Locale.ROOT)
                + "." + TestData.toAsciiLatin(lastName).toLowerCase(Locale.ROOT)
                + "@" + domain;

        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.clickOnRegistrationButton();

        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.waitUntilOpened();
        registrationPage.registerNewUser(
                firstName,
                lastName,
                email,
                "user_" + System.nanoTime(),
                TestData.randomPassword(),
                TestData.confirmRandomPassword());

        BankPage bankPage = new BankPage();
        bankPage.waitUntilOpened();

        bankPage.shouldHaveLoggedInUser(email);

        assertThat(registrationPage.getRegistrationErrorTextOrNull()).isNull();
    }
}
