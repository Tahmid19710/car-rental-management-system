package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.service.UserService;


import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/users")
public class UserController {



    private final UserService userService;



    public UserController(
            UserService userService
    ){

        this.userService = userService;

    }









    // Create User

    @PostMapping
    public User createUser(

            @RequestBody User user

    ){

        return userService.saveUser(user);

    }









    // Get All Users

    @GetMapping
    public List<User> getAllUsers(){


        return userService.getAllUsers();


    }









    // Get User By ID

    @GetMapping("/{id}")
    public User getUserById(

            @PathVariable Long id

    ){


        return userService.getUserById(id);


    }









    // Login API

    @PostMapping("/login")
    public User login(

            @RequestParam String email,

            @RequestParam String password

    ){


        return userService.login(
                email,
                password
        );


    }









    // Update User

    @PutMapping("/{id}")
    public User updateUser(

            @PathVariable Long id,

            @RequestBody User user

    ){



        User oldUser = userService.getUserById(id);



        oldUser.setName(user.getName());

        oldUser.setPhone(user.getPhone());

        oldUser.setEmail(user.getEmail());

        oldUser.setPassword(user.getPassword());

        oldUser.setRole(user.getRole());

        oldUser.setAddress(user.getAddress());

        oldUser.setNid(user.getNid());

        oldUser.setLicenseNo(user.getLicenseNo());



        return userService.saveUser(oldUser);


    }









    // Delete User

    @DeleteMapping("/{id}")
    public String deleteUser(

            @PathVariable Long id

    ){



        userService.deleteUser(id);



        return "User deleted successfully";


    }



}