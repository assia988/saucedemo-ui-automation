package org.saucedemo.tests.data;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.saucedemo.framework.enums.ProductSortOption;
import org.saucedemo.tests.models.Product;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static org.saucedemo.framework.enums.ProductSortOption.LOW_TO_HIGH;
import static org.saucedemo.framework.enums.ProductSortOption.NAME_ASCENDING;

public final class ProductCatalog {
    private static final List<Product> PRODUCTS = loadProducts();

    private ProductCatalog() {}

    private static List<Product> loadProducts() {
        try (InputStream input = ProductCatalog.class
                .getResourceAsStream("/testdata/products.json")) {

            if (input == null) {
                throw new IllegalStateException(
                        "Missing /testdata/products.json on the classpath");
            }

            Product[] products = new ObjectMapper()
                    .readValue(input, Product[].class);

            return List.copyOf(Arrays.asList(products));

        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Failed to load product test data", e);
        }
    }


    public static Product findProductByName(String name) {
        return PRODUCTS.stream()
                .filter(product -> product.name().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found in catalog: " + name));
    }

    public static List<String> sortProductsByName(ProductSortOption sortOption) {
        List<String> productsNames = getProductsNames();
        return productsNames.stream()
                .sorted(
                        sortOption == NAME_ASCENDING ? Comparator.naturalOrder() : Comparator.reverseOrder()
                ).toList();

    }

    private static List<String> getProductsNames() {
        return PRODUCTS.stream().map(Product::name).toList();
    }

    private static List<BigDecimal> getProductsPrices() {
        return PRODUCTS.stream().map(Product::price).toList();
    }

    public static List<BigDecimal> sortProductsByPrice(ProductSortOption sortOption) {
        List<BigDecimal> productsPrices = getProductsPrices();
        return productsPrices
                .stream()
                .sorted(sortOption == LOW_TO_HIGH ? Comparator.naturalOrder() : Comparator.reverseOrder())
                .toList();
    }
}
