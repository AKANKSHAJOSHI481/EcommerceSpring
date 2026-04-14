package com.example.ecommercespring.gateway;

import com.example.ecommercespring.DTO.FakeStoreCategoryResponseDTO;
import com.example.ecommercespring.DTO.categoryDTO;
import com.example.ecommercespring.gateway.api.FakeStoreCategoryAPI;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class FakeStoreCategoryGateway implements icategoryGateway{
    private final FakeStoreCategoryAPI fakeStoreCategoryAPI;

    public FakeStoreCategoryGateway(FakeStoreCategoryAPI fakeStoreCategoryAPI) {
        this.fakeStoreCategoryAPI = fakeStoreCategoryAPI;
    }

    @Override
    public List<categoryDTO> getAllCategories() throws IOException {
        List<String> res =  this.fakeStoreCategoryAPI.getAllFakeCategories().execute().body();
        FakeStoreCategoryResponseDTO response =
                FakeStoreCategoryResponseDTO.builder()
                        .categories(res)
                        .build();
        if(response == null){
            throw new IOException("Unable to fetch Fake Store categories");
        }
        return response.getCategories().stream().map(
                category -> categoryDTO.builder().name(category).build()
        ).toList();
    }
}
