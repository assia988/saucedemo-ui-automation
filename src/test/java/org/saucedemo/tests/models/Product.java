package org.saucedemo.tests.models;

import java.math.BigDecimal;

public record Product(String name, String description, BigDecimal price, int quantity) {
}
