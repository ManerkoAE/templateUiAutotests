package test.selenium.cards;

import common.selenium.pages.BankPage;
import common.selenium.pages.bank.CardsPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import test.selenium.BaseAuthTest;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Bank")
@Feature("Cards")
@Story("Отображение карт после OTP")
@Tag("selenium-tests")
@Tag("smoke")
public class ShowCardsNumberPositiveTest extends BaseAuthTest {

    @Tag("s3")
    @Test
    @Description("Проверка отображения карт после прохождения OTP-верификации")
    @Severity(SeverityLevel.NORMAL)
    public void showCards() {

        BankPage bankPage = new BankPage(driver);
        bankPage.clickShowCardDetails();

        CardsPage cardsPage = new CardsPage(driver);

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
