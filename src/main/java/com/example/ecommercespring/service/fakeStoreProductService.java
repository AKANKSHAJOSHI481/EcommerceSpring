package com.example.ecommercespring.service;

import com.example.ecommercespring.DTO.productDTO;
import com.example.ecommercespring.gateway.iproductGateway;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class fakeStoreProductService implements iProductService{
    public fakeStoreProductService(iproductGateway productGateway) {
        this.productGateway = productGateway;
    }

    private final iproductGateway productGateway;
    @Override
    public List<productDTO> getAllProducts() throws IOException {
        return this.productGateway.getAllProducts();
    }

    @Override
    public productDTO getProductbyId(Long id) throws IOException {
        return this.productGateway.getProductById(id);
    }

    @Override
    public productDTO createProduct(productDTO body) throws IOException {
        return this.productGateway.createProduct(body);
    }
}
