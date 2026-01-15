package com.example.demo.mappers;

import com.example.demo.dtos.UserDTO;
import com.example.demo.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toUserDTO(User user)
    {
        return new UserDTO(user.getId(), user.getUsername(), user.getFirstName(),
                user.getDob(), user.getMessageList());

//        UserDTO userDTO = new UserDTO();
//        userDTO.setId(user.getId());
    }

    public User toUser(UserDTO userDTO)
    {
        return User.builder()
                .id(userDTO.getId())
                .username(userDTO.getUsername())
                .firstName(userDTO.getFirstName())
                .dob(userDTO.getDob())
                .messageList(userDTO.getMessageList())
                .build();
    }
}
