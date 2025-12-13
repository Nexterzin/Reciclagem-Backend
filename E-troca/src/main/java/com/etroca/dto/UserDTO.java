package com.etroca.dto;

import com.etroca.entity.User; 
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;

    public UserDTO(User user) {
        this.id = user.getId();
        this.username = user.getDisplayName(); 
        this.email = user.getEmail();
    }
}
