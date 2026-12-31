package org.saucedemo.framework.components;


import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;

public abstract class ProductComponent {
    protected final WebElement webElement;
    protected final WebDriver driver;

    public ProductComponent(WebDriver driver, WebElement webElement) {
        this.webElement = webElement;
        this.driver = driver;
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

    public abstract boolean isImageDisplayed();

    public abstract String getAddToCartText();

    public abstract boolean isAddToCartEnabled();
    public abstract void clickAddToCart();

    public BigDecimal getPriceAsBigDecimal() {
        String price = getPrice();
        return new BigDecimal(price.replace("$", StringUtils.EMPTY).strip());
    }
}
