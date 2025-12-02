package com.mymkch.MyMKCH.mapper;

import com.mymkch.MyMKCH.dto.UserDTO;
import com.mymkch.MyMKCH.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toUserDTO(User user);
    User toUser(UserDTO userDTO);
}
