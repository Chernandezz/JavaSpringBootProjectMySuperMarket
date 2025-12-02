package com.mymkch.MyMKCH.dto;

import com.mymkch.MyMKCH.enums.UserRole;
import lombok.Data;

import java.util.UUID;
@Data
public class UserDTO {
    private UUID id;
    private String email;
    private UserRole role;
}
