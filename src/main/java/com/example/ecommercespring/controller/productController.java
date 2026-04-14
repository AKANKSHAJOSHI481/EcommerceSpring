package com.example.ecommercespring.controller;

import com.example.ecommercespring.DTO.productDTO;
import com.example.ecommercespring.service.iProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("api/products")
public class productController {
    private final iProductService productService;

    public productController(iProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    public List<productDTO> getAllProducts() throws IOException {
        return productService.getAllProducts();
    }
}
