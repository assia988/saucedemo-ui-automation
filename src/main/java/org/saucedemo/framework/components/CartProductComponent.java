package org.saucedemo.framework.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartProductComponent {
    private final WebElement webElement;
    private final WebDriver driver;

    public CartProductComponent(WebDriver driver, WebElement webElement) {
        this.driver = driver;
        this.webElement = webElement;
    }

    public String getName() {
        return webElement.findElement(By.cssSelector("[data-test='inventory-item-name']")).getText();
    }

    public String getDescription() {
        return webElement.findElement(By.cssSelector("[data-test='inventory-item-desc']")).getText();
    }

    public String getPrice() {
        return webElement.findElement(By.cssSelector("[data-test='inventory-item-price']")).getText();
    }

    public int getQuantity() {
        return Integer.parseInt(webElement.findElement(By.cssSelector("[data-test='item-quantity']")).getText());
    }

    public String getRemoveProductButtonText() {
        return webElement.findElement(By.cssSelector("[data-test^='remove-']")).getText();
    }

    public void clickRemoveProductButton() {
        webElement.findElement(By.cssSelector("[data-test^='remove-']")).click();
    }
    public boolean isRemoveProductButtonEnabled() {
        return webElement.findElement(By.cssSelector("[data-test^='remove-']")).isEnabled();
    }
}
