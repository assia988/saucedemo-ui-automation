package org.saucedemo.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.saucedemo.framework.enums.ProductSortOption;
import org.saucedemo.framework.components.InventoryProductComponent;
import org.saucedemo.framework.waits.WaitingUtils;

import java.util.List;
import java.util.NoSuchElementException;

public class InventoryPage extends BasePage{

    private By productsHeadingLocator = By.cssSelector("[data-test='title']");
    private By shoppingCartLocator = By.cssSelector("[data-test='shopping-cart-link']");
    private By shoppingCartBadgeLocator = By.cssSelector("[data-test='shopping-cart-badge']");
    private By inventoryItemLocator = By.cssSelector("[data-test='inventory-item']");
    private By productSortLocator = By.cssSelector("[data-test='product-sort-container']");
    private By headerSecondaryContainerTitleLocator = By.cssSelector("[data-test='secondary-header'] span[data-test='title']");

    public InventoryPage(WebDriver driver) {
        super(driver);
        //Validate that the current page is actually Inventory
        verifyUrlContains("inventory");
    }

    public String getPageHeading() {
        return WaitingUtils.waitUntilVisible(driver, productsHeadingLocator).getText();
    }

    public List<InventoryProductComponent> getAllProducts() {
        return WaitingUtils.waitUntilAllVisible(driver, inventoryItemLocator)
                .stream()
                .map(element -> new InventoryProductComponent(driver, element))
                .toList();
    }

    public InventoryProductComponent findProductByName(String name) {
        return getAllProducts().stream()
                .filter(product -> product.getName().equals(name))
                .findFirst().orElseThrow(() ->
                        new NoSuchElementException("Product not found: " + name));
    }

    private void selectProductSortOption(ProductSortOption option) {
        Select select = new Select(WaitingUtils.waitUntilVisible(driver, productSortLocator));
        select.selectByValue(option.getFilterOption());
    }

    public List<InventoryProductComponent> sortProductsBy(ProductSortOption option) {
        selectProductSortOption(option);
        return getAllProducts();
    }

    public ProductDetailsPage clickInventoryItemName(String name) {
        findProductByName(name).clickName();
        return new ProductDetailsPage(driver);
    }

    public String getInventorySecondaryHeaderTitle() {
        return WaitingUtils.waitUntilVisible(driver, headerSecondaryContainerTitleLocator)
                .getText();
    }

    public void addProductToCart(String productName) {
        findProductByName(productName)
                .clickAddToCart();
    }

    public CartPage visitCart() {
        driver.findElement(shoppingCartLocator)
                .click();
        return new CartPage(driver);
    }

    public Integer getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(shoppingCartBadgeLocator);
        if (badges.isEmpty()) {
            return null;
        }
        return Integer.parseInt(badges.getFirst().getText());
    }

    public boolean isCartBadgeDisplayed() {
        return driver.findElements(shoppingCartBadgeLocator)
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }




}
