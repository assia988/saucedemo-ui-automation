package org.saucedemo.framework.models;


import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;

public class ProductComponent {
    private final WebElement webElement;

    public ProductComponent(WebElement webElement) {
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

    public boolean isImageDisplayed() {
        return webElement.findElement(By.cssSelector(".inventory_item_img img")).isDisplayed();

    }

    public String getAddToCartText() {
        return webElement.findElement(By.cssSelector("button[data-test^='add-to-cart-']")).getText();
    }

    public boolean isAddToCartEnabled() {
        return webElement.findElement(By.cssSelector("button[data-test^='add-to-cart-']")).isEnabled();
    }

    public BigDecimal getPriceAsBigDecimal() {
        String price = getPrice();
        return new BigDecimal(price.replace("$", StringUtils.EMPTY).strip());
    }
}
