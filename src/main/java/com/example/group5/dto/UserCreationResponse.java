package com.example.group5.dto;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCreationResponse {
    private String email;
    private String firstName;
    private String lastName;
    private String address;
    private Date birthday;
    private String phone;
}
