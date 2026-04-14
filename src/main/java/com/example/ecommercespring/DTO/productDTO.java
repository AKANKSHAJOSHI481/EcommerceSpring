package com.example.ecommercespring.DTO;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class productDTO {
    private Integer id;
    private String title;
    private Double price;
    private String description;
    private String category;
    private String image;
}
