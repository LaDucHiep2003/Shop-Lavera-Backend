package com.example.shop_LAVERA.Model.Response;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductsResponse {
    Long id;
    String title;
    Long price;
    Long newPrice;
    Long discount;
    Long quantity;
    String thumbnail;
    String origin;
    Long brandId;
}
