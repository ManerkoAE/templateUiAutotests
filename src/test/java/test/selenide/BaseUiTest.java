package test.selenide;

import com.codeborne.selenide.Configuration;
import common.core.AllureResultsCleaner;
import config.TestConfig;
import org.junit.jupiter.api.BeforeAll;
import test.BaseTest;

import java.util.concurrent.TimeUnit;

public class BaseUiTest extends BaseTest {

    @BeforeAll
    public static void configureSelenide() {
        AllureResultsCleaner.cleanOnce();

        Configuration.baseUrl = TestConfig.INSTANCE.baseBankUrl();
        Configuration.browser = TestConfig.INSTANCE.browser();
        Configuration.headless = TestConfig.INSTANCE.headless();
        Configuration.timeout =
                TimeUnit.SECONDS.toMillis(TestConfig.INSTANCE.explicitWait());
        Configuration.pageLoadTimeout =
                TimeUnit.SECONDS.toMillis(TestConfig.INSTANCE.pageLoadTimeout());
        Configuration.browserSize = "1920x1080";
    }
}
