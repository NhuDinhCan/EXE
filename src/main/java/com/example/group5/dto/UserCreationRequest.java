package com.example.group5.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCreationRequest {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String address;
    private LocalDate birthday;
    private String phone;

}
