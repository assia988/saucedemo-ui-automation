package org.saucedemo.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.saucedemo.framework.enums.ProductSortOption;
import org.saucedemo.framework.models.ProductComponent;
import org.saucedemo.framework.waits.WaitingUtils;

import java.util.List;
import java.util.NoSuchElementException;

public class InventoryPage {
    private final WebDriver driver;

    private static final By productsHeadingLocator = By.cssSelector("[data-test='title']");
    private static final By shoppingCartLocator = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By shoppingCartBadgeLocator = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By inventoryItemLocator = By.cssSelector("[data-test='inventory-item']");
    private static final By inventoryItemNameLocator = By.cssSelector("[data-test='inventory-item-name']");
    private static final By productSortLocator = By.cssSelector("[data-test='product-sort-container']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        //Validate that the current page is actually Inventory
        verifyPageIsLoaded();
    }

    private void verifyPageIsLoaded() {
        try {
            WaitingUtils.waitUntilUrlContains(driver, "inventory");
        } catch (TimeoutException e) {
            throw new IllegalStateException(
                    "This is not the inventory page: " + driver.getCurrentUrl(), e);
        }
    }

    public String getPageHeading() {
        return WaitingUtils.waitUntilVisible(driver, productsHeadingLocator).getText();
    }

    public List<ProductComponent> getAllProducts() {
        return WaitingUtils.waitUntilAllVisible(driver, inventoryItemLocator)
                .stream()
                .map(ProductComponent::new)
                .toList();
    }

    public ProductComponent findProductByName(String name) {
        return getAllProducts().stream()
                .filter(product -> product.getName().equals(name))
                .findFirst().orElseThrow(() ->
                        new NoSuchElementException("Product not found: " + name));
    }

    private void selectProductSortOption(ProductSortOption option) {
        Select select = new Select(WaitingUtils.waitUntilVisible(driver, productSortLocator));
        select.selectByValue(option.getFilterOption());
    }

    public List<ProductComponent> sortProductsBy(ProductSortOption option) {
        selectProductSortOption(option);
        return getAllProducts();
    }



}
