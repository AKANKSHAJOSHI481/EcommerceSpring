package com.example.ecommercespring.gateway;

import com.example.ecommercespring.DTO.categoryDTO;

import java.io.IOException;
import java.util.List;

public interface icategoryGateway {
    List<categoryDTO> getAllCategories() throws IOException;
}
