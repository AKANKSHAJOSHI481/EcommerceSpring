package com.example.ecommercespring.service;

import com.example.ecommercespring.DTO.productDTO;

import java.io.IOException;
import java.util.List;

public interface iProductService {
    List<productDTO> getAllProducts() throws IOException;
    productDTO getProductbyId(Long id) throws IOException;
    productDTO createProduct(productDTO body) throws IOException;
}
