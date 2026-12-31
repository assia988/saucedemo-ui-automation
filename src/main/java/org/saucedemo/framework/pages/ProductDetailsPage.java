package org.saucedemo.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.saucedemo.framework.components.ProductComponent;
import org.saucedemo.framework.components.ProductDetailsComponent;
import org.saucedemo.framework.waits.WaitingUtils;

public class ProductDetailsPage extends BasePage {

    private By inventoryDetailsLocator = By.className("inventory_details_container");
    private By backToProductsLocator = By.id("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
        verifyUrlContains("?id=");
    }

    public ProductComponent getProductDetails() {
        WebElement product = WaitingUtils.waitUntilVisible(driver, inventoryDetailsLocator);
        return new ProductDetailsComponent(driver, product);
    }

    public InventoryPage clickBackToProductsPage() {
        WaitingUtils.waitUntilVisible(driver, backToProductsLocator).click();
        return new InventoryPage(driver);
    }

}
