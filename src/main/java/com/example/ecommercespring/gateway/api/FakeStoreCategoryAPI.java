package com.example.ecommercespring.gateway.api;

import com.example.ecommercespring.DTO.FakeStoreCategoryResponseDTO;
import com.example.ecommercespring.DTO.FakeStoreProductResponseDTO;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.http.GET;

import java.io.IOException;
import java.util.List;

@Component
public interface FakeStoreCategoryAPI {
    @GET("products/categories")
    Call<List<String>> getAllFakeCategories() throws IOException;

    @GET("products")
    Call<List<FakeStoreProductResponseDTO>> getAllFakeProducts() throws IOException;

}
