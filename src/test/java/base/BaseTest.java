package base;

import org.openqa.selenium.WebDriver;
import org.saucedemo.framework.config.Config;
import org.saucedemo.framework.driver.DriverFactory;
import org.saucedemo.framework.driver.DriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    private static final String PAGE_LOAD_TIMEOUT_KEY = "page.load.timeout";
    private static final String URL_KEY = "url";

    @BeforeMethod
    public void setup() {
        WebDriver driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(
                Config.getInt(PAGE_LOAD_TIMEOUT_KEY)));

        driver.get(Config.get(URL_KEY));

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

}
