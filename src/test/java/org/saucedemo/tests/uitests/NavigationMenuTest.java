package org.saucedemo.tests.uitests;

import org.saucedemo.framework.components.NavigationMenu;
import org.saucedemo.framework.pages.InventoryPage;
import org.saucedemo.framework.pages.LoginPage;
import org.saucedemo.tests.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.saucedemo.tests.data.constants.TestData.Products.*;
import static org.saucedemo.tests.data.constants.TestData.Users.PASSWORD;
import static org.saucedemo.tests.data.constants.TestData.Users.STANDARD_USER;

public class NavigationMenuTest extends BaseTest {
    @BeforeMethod
    public void RequiredSetup() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(STANDARD_USER, PASSWORD);
    }

    @Test
    public void testResetAppState() {
        var inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart(BACKPACK);
        inventoryPage.addProductToCart(BIKE_LIGHT);
        inventoryPage.addProductToCart(FLEECE_JACKET);

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 3);

        var navigationMenu = new NavigationMenu(driver);
        navigationMenu.resetAppState();

        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed());

    }

}
