package org.saucedemo.framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.saucedemo.framework.config.Config;

public class DriverFactory {

    private static final String BROWSER_KEY = "browser";

    public static WebDriver createDriver() {
        String browser = Config.get(BROWSER_KEY);

        return switch(browser.toLowerCase()) {
            case "chrome" -> new ChromeDriver();
            case "firefox" -> new FirefoxDriver();
            case "edge" -> new EdgeDriver();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

}
