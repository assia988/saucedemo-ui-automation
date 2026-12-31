package org.saucedemo.framework.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.saucedemo.framework.waits.WaitingUtils;

public class NavigationMenu {
    private final WebDriver driver;

    private By resetSideBareLocator = By.id("reset_sidebar_link");
    private By burgerMenuLocator = By.id("react-burger-menu-btn");
    private By closeMenuLocator = By.id("react-burger-cross-btn");
    private By shoppingCartBadgeLocator = By.cssSelector("[data-test='shopping-cart-badge']");

    public NavigationMenu(WebDriver driver) {
        this.driver = driver;
    }

    public void openMenu() {
        WaitingUtils.waitUntilClickable(driver, burgerMenuLocator).click();
    }

    public void closeMenu() {
        WaitingUtils.waitUntilClickable(driver, closeMenuLocator).click();
    }

    public void resetAppState() {
        openMenu();
        WaitingUtils.waitUntilClickable(driver, resetSideBareLocator).click();
        closeMenu();
        WaitingUtils.waitUntilInvisible(driver, shoppingCartBadgeLocator);
        driver.navigate().refresh();
    }

}
