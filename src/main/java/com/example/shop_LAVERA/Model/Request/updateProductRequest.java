package com.example.shop_LAVERA.Model.Request;


import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class updateProductRequest {
    Long id;
    String title;
    Long price;
    String origin;
    Long quantity;
    Long discount;
    MultipartFile thumbnail;
    Long brandId;
}
