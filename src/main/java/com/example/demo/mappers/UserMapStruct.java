package com.example.demo.mappers;

import com.example.demo.dtos.UserDTO;
import com.example.demo.entities.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapStruct {
    UserDTO toUserDTO(User user);
    List<UserDTO> toUserDTOList(List<User> userList);
    User toUser(UserDTO userDTO);
    List<User> toUserList(List<UserDTO> userDTOList);
}
