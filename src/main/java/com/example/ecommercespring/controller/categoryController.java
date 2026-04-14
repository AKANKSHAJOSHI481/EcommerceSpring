package com.example.ecommercespring.controller;

import com.example.ecommercespring.DTO.categoryDTO;
import com.example.ecommercespring.service.fakeStoreCategoryService;
import com.example.ecommercespring.service.iCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("api/categories")
public class categoryController {
    private final iCategoryService categoryService;

    public categoryController(iCategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<categoryDTO>> getAllCategory() throws IOException {
        List<categoryDTO> response =  this.categoryService.getAllCategories();
        return ResponseEntity.ok(response);
    }



}
