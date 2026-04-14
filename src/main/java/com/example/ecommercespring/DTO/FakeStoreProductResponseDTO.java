package com.example.ecommercespring.DTO;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FakeStoreProductResponseDTO {
    private Integer id;
    private String title;
    private Double price;
    private String description;
    private String category;
    private String image;
    private ratingDTO rating;
}
