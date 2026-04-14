package com.example.ecommercespring.DTO;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ratingDTO {
    private Double rate;
    private Integer count;
}
