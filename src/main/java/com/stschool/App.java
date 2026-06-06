package com.stschool;

import com.stschool.product.Product;
import com.stschool.product.StockAvailability;

public class App {
    public static void main(String[] args) {

        Product product = Product.builder()
                .id(1)
                .name("mobile phone")
                .maxRetailPrice(5000)
                .discountPercentage(10)
                .stockAvailability(StockAvailability.AVAILABLE)
                .company("Redmi")
                .category("Mobile")
                .manufacturedYear(2003)
                .build();

        System.out.println(product);
    }
}