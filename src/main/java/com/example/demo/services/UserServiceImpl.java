package com.example.demo.services;

import com.example.demo.dtos.UserDTO;
import com.example.demo.entities.User;
import com.example.demo.mappers.UserMapper;
import com.example.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.cfg.MapperBuilder;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final MapperBuilder mapperBuilder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper, MapperBuilder mapperBuilder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.mapperBuilder = mapperBuilder;
    }

    // CRUD

    // READ Singleton
    public UserDTO getUserById(Long id)
    {
        User user = userRepository.findById(id).orElse(null);
        return userMapper.toUserDTO(user);
    }


    // READ Collection
    public List<User> getAllUsers()
    {
        return (List<User>) userRepository.findAll();
    }

    // SAVE
    public UserDTO saveUser(UserDTO userDTO)
    {
        User user = userMapper.toUser(userDTO);
        user = userRepository.save(user);
        return userMapper.toUserDTO(user);
    }

    // DELETE
    public void deleteUserById(Long id)
    {
        userRepository.deleteById(id);
    }

}
