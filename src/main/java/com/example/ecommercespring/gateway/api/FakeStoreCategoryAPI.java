package com.example.ecommercespring.gateway.api;

import com.example.ecommercespring.DTO.FakeStoreCategoryResponseDTO;
import com.example.ecommercespring.DTO.FakeStoreProductResponseDTO;
import com.example.ecommercespring.DTO.productDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

import java.io.IOException;
import java.util.List;

@Component
public interface FakeStoreCategoryAPI {
    @GET("products/categories")
    Call<List<String>> getAllFakeCategories() throws IOException;

    @GET("products")
    Call<List<FakeStoreProductResponseDTO>> getAllFakeProducts() throws IOException;

    @GET("products/{id}")
    Call<FakeStoreProductResponseDTO> getFakeProductById(@Path("id") long id) throws IOException;

    @POST("products")
    Call<productDTO> createProduct(@Body productDTO product) throws IOException;
}
