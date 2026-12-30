package org.saucedemo.framework.enums;

public enum ProductSortOption {
    NAME_ASCENDING("az"),
    NAME_DESCENDING("za"),
    LOW_TO_HIGH("lohi"),
    HIGH_TO_LOW("hilo");
    private final String filterOption;

    ProductSortOption(String filterOption) {
        this.filterOption = filterOption;
    }

    public String getFilterOption() {
        return filterOption;
    }

}
