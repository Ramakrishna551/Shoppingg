package com.ecom;

import com.ecom.entity.Product;
import com.ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {
        if (productService.getAllProducts().isEmpty()) {
            productService.saveProduct(new Product("Smartphone", "Latest model with 5G.", 699.99, "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3"));
            productService.saveProduct(new Product("Laptop", "High performance laptop for development.", 1199.99, "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3"));
            productService.saveProduct(new Product("Headphones", "Noise-cancelling wireless headphones.", 199.99, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3"));
            productService.saveProduct(new Product("Smartwatch", "Keep track of your fitness.", 149.99, "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3"));
            productService.saveProduct(new Product("Camera", "DSLR camera for professional photos.", 899.99, "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3"));
            productService.saveProduct(new Product("Tablet", "Portable tablet for reading and movies.", 349.99, "https://images.unsplash.com/photo-1561154464-82e9adf32764?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3"));
        }
    }
}
