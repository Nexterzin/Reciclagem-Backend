package com.etroca.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserRegisterDTO {
    private String email;
    private String password;
    private String username;
    private String location;
}
