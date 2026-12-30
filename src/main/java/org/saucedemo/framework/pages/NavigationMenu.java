package org.saucedemo.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationMenu {
    private final WebDriver driver;

    private static final By resetSideBareLocator = By.cssSelector("data-test=['reset-sidebar-link']");
    private static final By burgerMenuLocator = By.id("react-burger-menu-btn");

    public NavigationMenu(WebDriver driver) {
        this.driver = driver;
    }

    public void openMenu() {
        driver.findElement(burgerMenuLocator).click();
    }

    public void resetAppState() {
        openMenu();
        driver.findElement(resetSideBareLocator).click();
    }

}
