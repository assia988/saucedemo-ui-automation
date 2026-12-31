package org.saucedemo.framework.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryProductComponent extends ProductComponent {

    public InventoryProductComponent(WebDriver driver, WebElement webElement) {
        super(driver, webElement);
    }

    @Override
    public String getAddToCartText() {
        return webElement.findElement(By.cssSelector("button[data-test^='add-to-cart-']")).getText();
    }

    @Override
    public boolean isAddToCartEnabled() {
        return webElement.findElement(By.cssSelector("button[data-test^='add-to-cart-']")).isEnabled();
    }

    @Override
    public void clickAddToCart() {
        webElement.findElement(By.cssSelector("button[data-test^='add-to-cart-']")).click();
    }

    @Override
    public boolean isImageDisplayed() {
        return webElement.findElement(By.cssSelector(".inventory_item_img img")).isDisplayed();
    }

    public void clickName() {
        webElement.findElement(By.cssSelector("[data-test$='-title-link']")).click();
    }
}
