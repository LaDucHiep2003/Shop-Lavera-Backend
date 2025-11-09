package com.example.shop_LAVERA.Model.Request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class createUserRequest {
    String username;
    String password;
    String fullName;
    String email;
    String phone;
    String role = "user";
}
