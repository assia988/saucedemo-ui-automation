package org.saucedemo.tests.uitests;

import org.saucedemo.framework.config.Config;
import org.saucedemo.framework.pages.InventoryPage;
import org.saucedemo.framework.pages.LoginPage;
import org.saucedemo.tests.base.BaseTest;
import org.saucedemo.tests.data.providers.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.saucedemo.tests.data.constants.TestMessages.REQUIRED_LOGIN_MESSAGE;


public class LoginTest extends BaseTest {

    @Test(dataProvider = "validLoginData", dataProviderClass = LoginDataProvider.class)
    public void testSuccessfulAuthentication(String username, String password) {
        var loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLogin();

        Assert.assertEquals(inventoryPage.getPageHeading(), "Products");
    }

    @Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class)
    public void testLoginWithInvalidCredentialsDisplaysError(String username, String password, String errorMessage) {
        var loginPage = new LoginPage(driver);
        loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLoginExpectingError();
        Assert.assertEquals(loginPage.getLoginErrorMessage(), errorMessage);

    }

    @Test
    public void testAccessToInventoryPageAsGuestDisplaysError() {
        driver.get(Config.get(URL_KEY) + "inventory.html");

        var loginPage = new LoginPage(driver);
        Assert.assertEquals(loginPage.getLoginErrorMessage(),
                REQUIRED_LOGIN_MESSAGE);

    }



}
