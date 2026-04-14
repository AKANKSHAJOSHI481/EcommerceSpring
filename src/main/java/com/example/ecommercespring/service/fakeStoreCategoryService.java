package com.example.ecommercespring.service;

import com.example.ecommercespring.DTO.categoryDTO;
import com.example.ecommercespring.gateway.icategoryGateway;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class fakeStoreCategoryService implements iCategoryService{
    private final icategoryGateway categoryGateway;

    public fakeStoreCategoryService(icategoryGateway categoryGateway) {
        this.categoryGateway = categoryGateway;
    }

    @Override
    public List<categoryDTO> getAllCategories() throws IOException {
        return this.categoryGateway.getAllCategories();
    }
}
