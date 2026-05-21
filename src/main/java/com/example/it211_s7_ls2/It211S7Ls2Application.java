package com.example.it211_s7_ls2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class It211S7Ls2Application implements CommandLineRunner {

    private final ProductService productService;

    public It211S7Ls2Application(ProductService productService) {
        this.productService = productService;
    }

    public static void main(String[] args) {
        SpringApplication.run(It211S7Ls2Application.class, args);
    }

    @Override
    public void run(String... args) {
        productService.addProduct("Laptop");
    }
}