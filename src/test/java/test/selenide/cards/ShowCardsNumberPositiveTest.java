package test.selenide.cards;

import common.selenide.pages.BankPage;
import common.selenide.pages.bank.CardsPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenide.BaseAuthTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Cards")
@Story("Отображение карт после OTP")
@Tag("selenide-tests")
@Tag("smoke")
public class ShowCardsNumberPositiveTest extends BaseAuthTest {

    @Tag("sn3")
    @Test
    @Description("Проверка отображения карт после прохождения OTP-верификации")
    @Severity(SeverityLevel.NORMAL)
    public void showCards() {

        BankPage bankPage = new BankPage();
        bankPage.clickShowCardDetails();

        CardsPage cardsPage = new CardsPage();
        String expectedCode = cardsPage.getOtpCode();

        cardsPage.clickCopyCode();

        cardsPage.enterOtpCode(expectedCode);
        String actualCode = cardsPage.getOtpInputValue();
        Allure.step("Проверка корректности ввода кода", () -> {
            assertThat(expectedCode).isEqualTo(actualCode);
            cardsPage.submitOtp();
            cardsPage.waitUntilOtpFieldDisappears();
        });
    }
}
