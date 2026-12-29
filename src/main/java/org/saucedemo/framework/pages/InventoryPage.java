package org.saucedemo.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.saucedemo.framework.waits.WaitingUtils;

public class InventoryPage {
    private final WebDriver driver;

    private static final By productsHeadingLocator = By.cssSelector("[data-test='title']");


    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        verifyPageIsLoaded();
    }

    private void verifyPageIsLoaded() {
        try {
            WaitingUtils.waitUntilUrlContains(driver, "inventory");
        } catch (TimeoutException e) {
            throw new IllegalStateException(
                    "This is not the inventory page: " + driver.getCurrentUrl(), e);
        }
    }

    public String getPageHeading() {
        return WaitingUtils.waitUntilVisible(driver, productsHeadingLocator).getText();
    }



}
