package org.saucedemo.tests.uitests;

import org.saucedemo.framework.pages.InventoryPage;
import org.saucedemo.framework.pages.LoginPage;
import org.saucedemo.tests.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.saucedemo.tests.data.constants.TestData.Products.BACKPACK;
import static org.saucedemo.tests.data.constants.TestData.Products.INVENTORY_SECONDARY_HEADER_TITLE;
import static org.saucedemo.tests.data.constants.TestData.Users.PASSWORD;
import static org.saucedemo.tests.data.constants.TestData.Users.STANDARD_USER;

public class ProductDetailsTest extends BaseTest {

    @BeforeMethod
    public void RequiredSetup() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(STANDARD_USER, PASSWORD);
    }

    @Test
    public void testBackToProductsFromProductDetailsReturnsToInventoryPage() {
        var inventoryPage = new InventoryPage(driver);
        String inventorySecondaryHeaderTitle = inventoryPage.clickInventoryItemName(BACKPACK)
                .clickBackToProductsPage()
                .getInventorySecondaryHeaderTitle();

        Assert.assertEquals(inventorySecondaryHeaderTitle, INVENTORY_SECONDARY_HEADER_TITLE);
    }



}
