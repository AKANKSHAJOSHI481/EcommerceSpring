package com.example.ecommercespring.controller;

import com.example.ecommercespring.DTO.productDTO;
import com.example.ecommercespring.service.iProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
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

    @GetMapping("/{id}")
    public ResponseEntity<productDTO> getProductbyId(@PathVariable Long id) throws IOException{
        productDTO response =  productService.getProductbyId(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<productDTO> createProduct(@RequestBody productDTO product) throws IOException{
        productDTO response = productService.createProduct(product);
        return ResponseEntity.ok(response);
    }
}
