package com.example.ecommercespring.gateway;

import com.example.ecommercespring.DTO.FakeStoreProductResponseDTO;
import com.example.ecommercespring.DTO.productDTO;
import com.example.ecommercespring.gateway.api.FakeStoreCategoryAPI;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
@Component
public class FakeStoreProductGateway implements iproductGateway{
    private final FakeStoreCategoryAPI fakeStoreCategoryAPI;

    public FakeStoreProductGateway(FakeStoreCategoryAPI fakeStoreCategoryAPI) {
        this.fakeStoreCategoryAPI = fakeStoreCategoryAPI;
    }

    @Override
    public List<productDTO> getAllProducts() throws IOException {
        List<FakeStoreProductResponseDTO> response = this.fakeStoreCategoryAPI.getAllFakeProducts().execute().body();
        if(response == null){
            throw new IOException("Unable to fetch Fake Store categories");
        }
        return response.stream().map(
                product -> productDTO.builder()
                        .id(product.getId())
                        .title(product.getTitle())
                        .price(product.getPrice())
                        .category(product.getCategory())
                        .description(product.getDescription())
                        .build()
        ).toList();
    }

    @Override
    public productDTO getProductById(Long Id) throws IOException {
        FakeStoreProductResponseDTO response = this.fakeStoreCategoryAPI.getFakeProductById(Id).execute().body();
        if(response == null){
            throw new IOException("Unable to fetch Fake Store Product by Id");
        }
        return productDTO.builder()
                .id(response.getId())
                .title(response.getTitle())
                .price(response.getPrice())
                .description(response.getDescription())
                .category(response.getCategory())
                .build();
    }

    @Override
    public productDTO createProduct(productDTO product) throws IOException {
        productDTO response = this.fakeStoreCategoryAPI.createProduct(product).execute().body();
        if(response == null){
            throw new IOException("Unable to create a new product");
        }
        return response;
    }


}
