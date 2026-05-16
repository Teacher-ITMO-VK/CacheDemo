package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @Autowired
    private ProductService productService;

    @GetMapping(value = "/get")
    public void get() {
        productService.clearCache();
    }
}
