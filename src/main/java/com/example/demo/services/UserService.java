package com.example.demo.services;

import com.example.demo.dtos.UserDTO;
import com.example.demo.entities.User;

import java.util.List;

public interface UserService {
    public UserDTO getUserById(Long id);
    public List<UserDTO> getAllUsers();
    public UserDTO saveUser(UserDTO userDTO);
    public void deleteUserById(Long id);
}
