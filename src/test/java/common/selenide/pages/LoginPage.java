package common.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    private static final SelenideElement USERNAME_INPUT = $("#username");
    private static final SelenideElement PASSWORD_INPUT = $("#password");
    private static final SelenideElement LOGIN_BUTTON = $("[data-testid='login-submit']");
    private static final SelenideElement LOGIN_ERROR = $("[data-testid='login-error']");
    private static final SelenideElement LOGIN_FORM = $(byXpath("//div/form"));
    private static final SelenideElement REGISTRATION_BUTTON = $("[data-testid='link-to-register']");

    @Override
    protected PagePath path() {
        return PagePath.LOGIN;
    }

    @Step("Войти как {login}")
    public void loginAs(String login, String password) {
        USERNAME_INPUT.setValue(login);
        PASSWORD_INPUT.setValue(password);
        LOGIN_BUTTON.click();
    }

    @Step("Получить текст ошибки логина")
    public String getLoginErrorText() {
        return LOGIN_ERROR.shouldBe(visible).getText();
    }

    @Step("Проверить, что форма логина отображается")
    public boolean isLoginFormVisible() {
        return LOGIN_FORM.is(visible);
    }

    @Step("Перейти на страницу регистрации")
    public void clickOnRegistrationButton() {
        REGISTRATION_BUTTON.click();
    }

}
