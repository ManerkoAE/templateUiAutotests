package common.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class RegistrationPage extends BasePage {

    private static final SelenideElement FIRST_NAME_INPUT = $("#firstName");
    private static final SelenideElement LAST_NAME_INPUT = $("#lastName");
    private static final SelenideElement EMAIL_INPUT = $("#email");
    private static final SelenideElement USER_NAME_INPUT = $("#username");
    private static final SelenideElement NEW_PASSWORD_INPUT = $("#password");
    private static final SelenideElement CONFIRM_PASSWORD_INPUT = $("#confirmPassword");
    private static final SelenideElement REGISTER_BUTTON = $("[data-testid='register-submit']");
    private static final SelenideElement REGISTER_ERROR = $("[data-testid='register-error']");

    @Override
    protected PagePath path() {
        return PagePath.REGISTER;
    }

    @Step("Заполнить форму регистрации")
    public void registerNewUser(String firstName, String lastName, String email, String randomLogin, String randomPassword, String confirmPassword) {
        FIRST_NAME_INPUT.setValue(firstName);
        LAST_NAME_INPUT.setValue(lastName);
        EMAIL_INPUT.setValue(email);
        USER_NAME_INPUT.setValue(randomLogin);
        NEW_PASSWORD_INPUT.setValue(randomPassword);
        CONFIRM_PASSWORD_INPUT.setValue(confirmPassword);
        REGISTER_BUTTON.click();
    }

    @Step("Получить сообщение HTML5-валидации email")
    public String getEmailValidationMessage() {
        return EMAIL_INPUT.getDomProperty("validationMessage");
    }

    public boolean isEmailInvalidByHtml5() {
        return Boolean.TRUE.equals(executeJavaScript(
                "return !arguments[0].checkValidity();",
                EMAIL_INPUT.getWrappedElement()));
    }

    @Step("Получить текст ошибки регистрации")
    public String getRegistrationErrorText() {
        return REGISTER_ERROR.shouldBe(visible).getText();
    }

    @Step("Получить текст ошибки регистрации или null")
    public String getRegistrationErrorTextOrNull() {
        return REGISTER_ERROR.exists() ? REGISTER_ERROR.getText() : null;
    }

    public boolean isRegistrationErrorDisplayed() {
        return REGISTER_ERROR.is(visible);
    }
}
