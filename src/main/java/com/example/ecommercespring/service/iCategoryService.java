package com.example.ecommercespring.service;

import com.example.ecommercespring.DTO.categoryDTO;

import java.io.IOException;
import java.util.List;

public interface iCategoryService {

    List<categoryDTO> getAllCategories() throws IOException;
}
