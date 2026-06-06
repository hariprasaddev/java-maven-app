package com.stschool.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private int id;
    private String name;
    private int maxRetailPrice;
    private int discountPercentage;
    private StockAvailability stockAvailability;
    private String company;
    private String category;
    private int manufacturedYear;


}
