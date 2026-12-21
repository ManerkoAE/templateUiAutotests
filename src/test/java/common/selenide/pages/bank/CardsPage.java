package common.selenide.pages.bank;

import com.codeborne.selenide.SelenideElement;
import common.selenide.pages.BasePage;
import common.selenide.pages.PagePath;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class CardsPage extends BasePage {


    private final SelenideElement OTP_CODE = $("[data-testid='otp-code-value']");
    private final SelenideElement COPY_CODE_BUTTON = $("[title='Копировать код']");
    private final SelenideElement OTP_INPUT = $("[data-testid='otp-input']");
    private final SelenideElement OTP_SUBMIT = $("[data-testid='otp-submit-btn']");

    @Override
    protected PagePath path() {
        return PagePath.BANK;
    }

    @Step("Получить проверочный код")
    public String getOtpCode() {
        return OTP_CODE.shouldBe(visible).getText();
    }

    @Step("Скопировать проверочный код")
    public void clickCopyCode() {
        COPY_CODE_BUTTON.click();
    }

    @Step("Ввести проверочный код")
    public void enterOtpCode(String code) {
        OTP_INPUT.setValue(code);
    }

    @Step("Активировать поле для ввода проверочного кода")
    public String getOtpInputValue() {
        return OTP_INPUT.getValue();
    }

    @Step("Подтвердить проверочный код")
    public void submitOtp() {
        OTP_SUBMIT.click();
    }

    @Step("Подождать исчезновение поля")
    public void waitUntilOtpFieldDisappears() {
        OTP_SUBMIT.shouldBe(hidden);
    }
}
