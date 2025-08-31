package org.example.models;

import lombok.* ;

@Data
@Builder //PatternDesign

// @Getter
//@Setter
//@ToString
//@AllArgsConstructor
//@NoArgsConstructor
//@RequiredArgsConstructor

public class Product {
    // @ToString.Exclude
    @Builder.Default
    private int id= generateId (); // automatic

    private String name;
    private String description;
    private int price;
    private int quantity;

    private static int PRODUCT_NUMBER;

    private static int generateId() {
        return ++PRODUCT_NUMBER;
    }

    @Override
    public int hashCode () {
        return super.hashCode();
    }
}
