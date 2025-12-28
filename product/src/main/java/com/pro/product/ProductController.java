package com.pro.product;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/products")
@CrossOrigin
public class ProductController {

    private List<Product> products = new ArrayList<>();
    private AtomicLong idGenerator = new AtomicLong(1);

    // CREATE
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        product.setId(idGenerator.getAndIncrement());
        products.add(product);
        return product;
    }

    // READ
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    // UPDATE
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product updatedProduct) {

        for (Product product : products) {
            if (product.getId().equals(id)) {
                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());
                return product;
            }
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        products.removeIf(product -> product.getId().equals(id));
        return "Product deleted successfully";
    }
}
