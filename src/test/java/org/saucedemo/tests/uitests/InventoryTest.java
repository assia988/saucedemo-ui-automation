package org.saucedemo.tests.uitests;

import org.saucedemo.framework.enums.ProductSortOption;
import org.saucedemo.framework.models.ProductComponent;
import org.saucedemo.framework.pages.InventoryPage;
import org.saucedemo.framework.pages.LoginPage;
import org.saucedemo.tests.base.BaseTest;
import org.saucedemo.tests.data.ProductCatalog;
import org.saucedemo.tests.data.providers.InventoryDataProvider;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.saucedemo.tests.data.constants.TestData.Products.*;
import static org.saucedemo.tests.data.constants.TestData.Users.PASSWORD;
import static org.saucedemo.tests.data.constants.TestData.Users.STANDARD_USER;

public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void RequiredSetup() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(STANDARD_USER, PASSWORD);
    }

    @Test
    public void testInventoryProductCardShowsCorrectData() {
        var inventoryPage = new InventoryPage(driver);
        var actualProduct = inventoryPage.findProductByName(BACKPACK);
        var expectedProduct = ProductCatalog.findProductByName(BACKPACK);

        Assert.assertEquals(actualProduct.getName(), expectedProduct.name());
        Assert.assertEquals(actualProduct.getDescription(), expectedProduct.description());
        Assert.assertEquals(actualProduct.getPrice(),CURRENCY + expectedProduct.price());
        Assert.assertEquals(actualProduct.getAddToCartText(), ADD_TO_CART);
        Assert.assertTrue(actualProduct.isAddToCartEnabled());
        Assert.assertTrue(actualProduct.isImageDisplayed());

    }

    @Test
    public void testInventoryDisplaysListOfProducts() {
        var inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getAllProducts().size(), 6);
    }

    @Test(dataProvider = "sortByNameOptions", dataProviderClass = InventoryDataProvider.class)
    public void testProductsSortingByName(ProductSortOption productSortOption) {
        var inventoryPage = new InventoryPage(driver);
        List<String> actualResult = inventoryPage
                .sortProductsBy(productSortOption)
                .stream()
                .map(ProductComponent::getName)
                .toList();

        List<String> expectedResult = ProductCatalog.sortProductsByName(productSortOption);
        Assert.assertEquals(actualResult, expectedResult);
    }

    @Test(dataProvider = "sortByPriceOptions", dataProviderClass = InventoryDataProvider.class)
    public void testProductsSortingByPrice(ProductSortOption productSortOption) {
        var inventoryPage = new InventoryPage(driver);

        List<BigDecimal> actualResult = inventoryPage.sortProductsBy(productSortOption)
                .stream()
                .map(ProductComponent::getPriceAsBigDecimal)
                .toList();

        List<BigDecimal> expectedResult = ProductCatalog.sortProductsByPrice(productSortOption);
        Assert.assertEquals(actualResult, expectedResult);
    }

}
