package org.saucedemo.tests.data.providers;

import org.saucedemo.framework.enums.ProductSortOption;
import org.testng.annotations.DataProvider;


public class InventoryDataProvider {
    @DataProvider(name = "sortByNameOptions")
    public static Object[] getProductSortByNameOption() {
        return new Object[][] {
                {ProductSortOption.NAME_ASCENDING},
                {ProductSortOption.NAME_DESCENDING}
        };
    }

    @DataProvider(name = "sortByPriceOptions")
    public Object[][] sortByPriceOptions() {
        return new Object[][] {
                {ProductSortOption.LOW_TO_HIGH},
                {ProductSortOption.HIGH_TO_LOW}
        };
    }
}
