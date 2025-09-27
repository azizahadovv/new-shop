package com.example.demo.utils;


import com.example.demo.constructors.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class User {
    private UUID id;
    private String username;
    private String password;
    private String email;
    private Role role;

}
