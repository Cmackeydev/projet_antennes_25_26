package com.example.demo.services;

import com.example.demo.dtos.UserDTO;
import com.example.demo.entities.User;
import com.example.demo.mappers.UserMapStruct;
import com.example.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapStruct userMapStruct;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, UserMapStruct userMapStruct) {
        this.userRepository = userRepository;
        this.userMapStruct = userMapStruct;
    }

    // CRUD

    // READ Singleton
    public UserDTO getUserById(Long id)
    {
        User user = userRepository.findById(id).orElse(null);
        return userMapStruct.toUserDTO(user);
    }


    // READ Collection
    public List<UserDTO> getAllUsers()
    {
        List<User> userList = (List<User>) userRepository.findAll();
        return userMapStruct.toUserDTOList(userList);
    }

    // SAVE
    public UserDTO saveUser(UserDTO userDTO)
    {
        User user = userMapStruct.toUser(userDTO);
        user = userRepository.save(user);
        return userMapStruct.toUserDTO(user);
    }

    // DELETE
    public void deleteUserById(Long id)
    {
        userRepository.deleteById(id);
    }

}
