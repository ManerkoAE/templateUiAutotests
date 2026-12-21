package common.selenide.pages;


import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byPartialLinkText;
import static com.codeborne.selenide.Selenide.$;

public class BankPage extends BasePage {

    private static final SelenideElement TOGGLE_CARD_DETAILS = $("[data-testid='toggle-card-details']");
    private static final SelenideElement FAST_TRANSFER_BUTTON = $(byPartialLinkText("Fast transfer/Быстрый перевод"));
    private static final SelenideElement LOGOUT_BUTTON = $("[data-testid='logout-btn']");

    @Override
    protected PagePath path() {
        return PagePath.BANK;
    }

    @Step("нажать кнопку Подробной информации о картах")
    public void clickShowCardDetails() {
        TOGGLE_CARD_DETAILS.click();
    }

    @Step("Нажать кнопку \"Быстрый перевод\"")
    public void clickFastTransferButton() {
        FAST_TRANSFER_BUTTON.click();
    }

    @Step("Проверить, что пользователь с email {email} залогинен")
    public void shouldHaveLoggedInUser(String email) {
        $("[title='%s']".formatted(email)).shouldBe(visible);
    }

    @Step("Выйти из системы")
    public void logout() {
        LOGOUT_BUTTON.click();
    }
}
