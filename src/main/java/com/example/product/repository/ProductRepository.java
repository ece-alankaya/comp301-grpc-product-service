package com.example.product.repository;

import com.example.product.Product;
import java.util.List;
import java.util.Optional;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    private final List<Product> products = List.of(

            Product.newBuilder()
                    .setProductId(101)
                    .setName("Laptop")
                    .setDescription("Portable computer")
                    .setPrice(950.00)
                    .setAvailable(true)
                    .setCategory("Electronics")
                    .setRating(4.8f)
                    .build(),

            Product.newBuilder()
                    .setProductId(102)
                    .setName("Headphones")
                    .setDescription("Wireless headphones")
                    .setPrice(75.00)
                    .setAvailable(true)
                    .setCategory("Electronics")
                    .setRating(4.5f)
                    .build(),

            Product.newBuilder()
                    .setProductId(103)
                    .setName("Java Programming")
                    .setDescription("Java programming guide")
                    .setPrice(35.00)
                    .setAvailable(true)
                    .setCategory("Books")
                    .setRating(4.7f)
                    .build(),

            Product.newBuilder()
                    .setProductId(104)
                    .setName("Software Architecture")
                    .setDescription("Software architecture guide")
                    .setPrice(45.00)
                    .setAvailable(false)
                    .setCategory("Books")
                    .setRating(4.6f)
                    .build(),

            Product.newBuilder()
                    .setProductId(105)
                    .setName("Desk Lamp")
                    .setDescription("LED desk lamp")
                    .setPrice(30.00)
                    .setAvailable(true)
                    .setCategory("Home")
                    .setRating(4.2f)
                    .build(),

            Product.newBuilder()
                    .setProductId(106)
                    .setName("Coffee Machine")
                    .setDescription("Automatic coffee machine")
                    .setPrice(120.00)
                    .setAvailable(false)
                    .setCategory("Home")
                    .setRating(4.4f)
                    .build(),

            Product.newBuilder()
                    .setProductId(107)
                    .setName("Backpack")
                    .setDescription("Daily backpack")
                    .setPrice(55.00)
                    .setAvailable(true)
                    .setCategory("Accessories")
                    .setRating(4.3f)
                    .build(),

            Product.newBuilder()
                    .setProductId(108)
                    .setName("Watch")
                    .setDescription("Classic wristwatch")
                    .setPrice(85.00)
                    .setAvailable(true)
                    .setCategory("Accessories")
                    .setRating(4.1f)
                    .build()
    );

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();

        //throw new UnsupportedOperationException("TODO: implement findById");
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return products;
        //throw new UnsupportedOperationException("TODO: implement findAll");
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        return products.stream()
                .filter(product -> product.getAvailable())
                .toList();
        //throw new UnsupportedOperationException("TODO: implement findAvailable");
    }
}
