package com.example.ecommercespring.gateway;

import com.example.ecommercespring.DTO.productDTO;

import java.io.IOException;
import java.util.List;

public interface iproductGateway {
    List<productDTO> getAllProducts() throws IOException;
    productDTO getProductById(Long Id) throws IOException;
    productDTO createProduct(productDTO product) throws IOException;
}
