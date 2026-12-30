package org.saucedemo.tests.data.providers;

import org.testng.annotations.DataProvider;

import static org.saucedemo.tests.data.constants.TestMessages.*;

public class LoginDataProvider {

    @DataProvider(name="validLoginData")
    public static Object[][] getValidLoginData() {
        return new Object[][] {
                {"standard_user","secret_sauce"},
                {"performance_glitch_user","secret_sauce"}
        };
    }

    @DataProvider(name = "invalidLoginData")
    public static Object[][] getInvalidLoginData() {
        return new Object[][] {
                {"invalid_user","pwd", INVALID_CREDENTIALS_MESSAGE},
                {"invalid_user","secret_sauce", INVALID_CREDENTIALS_MESSAGE},
                {"standard_user","pwd", INVALID_CREDENTIALS_MESSAGE},
                {"locked_out_user","secret_sauce", LOCKED_OUT_MESSAGE},
                {"","", EMPTY_USERNAME_MESSAGE},
                {"standard_user","", EMPTY_PASSWORD_MESSAGE},
                {"","secret_sauce", EMPTY_USERNAME_MESSAGE}
        };
    }
}
