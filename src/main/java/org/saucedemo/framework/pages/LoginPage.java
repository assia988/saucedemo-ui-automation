package org.saucedemo.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.saucedemo.framework.waits.WaitingUtils;

public class LoginPage {
    private final WebDriver driver;

    private static final By usernameLocator = By.id("user-name");
    private static final By passwordLocator = By.id("password");
    private static final By loginLocator = By.id("login-button");
    private static final By errorMessageLocator = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    private WebElement username() {
        return driver.findElement(usernameLocator);
    }

    private WebElement password() {
        return driver.findElement(passwordLocator);
    }

    private WebElement login() {
        return driver.findElement(loginLocator);
    }

    public LoginPage enterUsername(String value) {
        username().sendKeys(value);
        return this;
    }

    public LoginPage enterPassword(String value) {
        password().sendKeys(value);
        return this;
    }

    public InventoryPage clickLogin() {
        login().click();
        return new InventoryPage(driver);
    }

    public LoginPage clickLoginExpectingError() {
        login().click();
        return this;
    }

    public String getLoginErrorMessage() {
        return WaitingUtils.waitUntilVisible(driver, errorMessageLocator).getText();
    }

    public InventoryPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }

}
