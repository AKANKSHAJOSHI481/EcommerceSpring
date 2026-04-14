package com.example.ecommercespring.config;

import com.example.ecommercespring.gateway.api.FakeStoreCategoryAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.Objects;

@Configuration
public class retrofitConfig {
    @Autowired
    private Environment env;
    @Bean
    public Retrofit retrofit(){

        return new Retrofit.Builder()
                .baseUrl(Objects.requireNonNull(env.getProperty("fake_url")))
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
    @Bean
    public FakeStoreCategoryAPI fakeStoreCategoryAPI(Retrofit retrofit){
        return retrofit.create(FakeStoreCategoryAPI.class);
    }
}
