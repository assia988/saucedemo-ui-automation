package org.saucedemo.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.saucedemo.framework.components.CartProductComponent;
import org.saucedemo.framework.waits.WaitingUtils;

import java.util.List;
import java.util.NoSuchElementException;

public class CartPage extends BasePage {

    private By cartItemLocator = By.className("cart_item");
    private By continueShoppingLocator = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
        verifyUrlContains("cart");
    }

    public List<CartProductComponent> getAllProducts() {
        return driver.findElements(cartItemLocator)
                .stream()
                .map(webElement -> new CartProductComponent(driver, webElement))
                .toList();
    }

    public CartProductComponent findProductByName(String name) {
        return getAllProducts()
                .stream().filter(product -> product.getName().equals(name))
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException("Product not found: " + name));
    }

    public int getCartProductsCount() {
        return getAllProducts().size();
    }

    public InventoryPage clickContinueShopping() {
        WaitingUtils.waitUntilClickable(driver, continueShoppingLocator).click();
        return new InventoryPage(driver);
    }


}
