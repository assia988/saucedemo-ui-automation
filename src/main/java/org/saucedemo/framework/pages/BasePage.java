package org.saucedemo.framework.pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.saucedemo.framework.waits.WaitingUtils;

public class BasePage {

    protected final WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void verifyUrlContains(String fraction) {
        try {
            WaitingUtils.waitUntilUrlContains(driver, fraction);
        } catch (TimeoutException e) {
            throw new IllegalStateException(
                    String.format( "This is not the %s page: %s", fraction, driver.getCurrentUrl()), e);
        }
    }
}
