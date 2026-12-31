package org.saucedemo.framework.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductDetailsComponent extends ProductComponent {

    public ProductDetailsComponent(WebDriver driver, WebElement webElement) {
        super(driver, webElement);
    }

    @Override
    public String getAddToCartText() {
        return webElement.findElement(By.id("add-to-cart")).getText();

    }

    @Override
    public boolean isAddToCartEnabled() {
        return webElement.findElement(By.id("add-to-cart")).isEnabled();
    }

    @Override
    public void clickAddToCart() {
        webElement.findElement(By.id("add-to-cart")).click();
    }

    @Override
    public boolean isImageDisplayed() {
        return webElement.findElement(By.cssSelector(".inventory_details_img_container img")).isDisplayed();
    }


}
