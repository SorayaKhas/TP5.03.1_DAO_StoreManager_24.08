package org.example.seeders;

import lombok.AllArgsConstructor;
import net.datafaker.Faker;
import org.example.models.Product;

import java.util.Locale;

@AllArgsConstructor

public class ProductSeeder {
    private static final Faker faker=new Faker(new Locale("fr")) ;

    public static void init() {
        for (int i=0; i<10; i++) {
            Product product= Product.builder()
                    .name(faker.commerce().productName())
                    .description(faker.lorem().sentence())
                    .price(faker.number().numberBetween(60,6000))
                    .quantity(faker.number().numberBetween(5,100))
                    .build(); // (id automatic Autoincrement) Product created

            }
        }
    }


