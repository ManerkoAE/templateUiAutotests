package test.selenium;

import common.core.AllureResultsCleaner;
import common.core.DriverFactory;
import common.core.DriverHolder;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import test.BaseTest;

public class BaseUiTest extends BaseTest {
    protected WebDriver driver;

    @BeforeAll
    public static void cleanAllureResultsOnce() {
        AllureResultsCleaner.cleanOnce();
    }

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.createDriver();
        DriverHolder.set(driver);
    }
}
