package common.selenide.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import config.TestConfig;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

public abstract class BasePage {

    protected abstract PagePath path();

    public String getUrl() {
        String baseUrl = TestConfig.INSTANCE.baseBankUrl();
        String normalizedBaseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        return normalizedBaseUrl + path().value();
    }

    public void open() {
        String pageUrl = getUrl();
        Allure.step("Открыть страницу " + pageUrl, () -> Selenide.open(pageUrl));
    }

    @Step("Дождаться открытия страницы")
    public void waitUntilOpened() {
        webdriver().shouldHave(url(getUrl()));
    }

    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }
}
