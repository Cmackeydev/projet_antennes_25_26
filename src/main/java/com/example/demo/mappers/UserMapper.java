package com.example.demo.mappers;

import com.example.demo.dtos.UserDTO;
import com.example.demo.entities.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {

    public UserDTO toUserDTO(User user)
    {
        return new UserDTO(user.getId(), user.getUsername(), user.getFirstName(),
                user.getDob(), user.getMessageList());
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

    public List<UserDTO> userDTOList(List<User> users) {
        return users.stream().map(this::toUserDTO).toList();
    }
}
