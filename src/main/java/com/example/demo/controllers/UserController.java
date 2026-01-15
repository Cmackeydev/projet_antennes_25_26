package com.example.demo.controllers;

import com.example.demo.dtos.UserDTO;
import com.example.demo.services.UserService;
import com.example.demo.services.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

    // GET SINGLETON
    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id)
    {
        return userService.getUserById(id);
    }

    // GET COLLECTION
    @GetMapping
    public List<UserDTO> getAllUsers()
    {
        return userService.getAllUsers();
    }

    // POST COLLECTION
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO createUser(@RequestBody UserDTO userDTO)
    {
        return userService.saveUser(userDTO);
    }

    // PUT SINGLETON : Mise à jour complète : 200 / 204
    // Doit exiger l'ensemble des propriétés obligatoires pour l'utilisateur
    // Si une propriété n'est pas renseignée, on considère que l'on prend sa valeur par défaut


    // PATCH SINGLETON : Mise à jour incrémentale 200 / 204
    // Ne modifie que les attributs qu'il reçoit

    // DELETE SINGLETON
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable Long id)
    {
        userService.deleteUserById(id);
    }


}
