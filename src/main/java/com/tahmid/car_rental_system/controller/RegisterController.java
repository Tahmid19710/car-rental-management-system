package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.service.UserService;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;



@Controller
public class RegisterController {



    private final UserService userService;




    public RegisterController(
            UserService userService
    ){

        this.userService = userService;

    }









    @GetMapping("/register")
    public String registerPage(

            Model model

    ){


        model.addAttribute(
                "user",
                new User()
        );


        return "register";


    }









    @PostMapping("/register/save")
    public String registerUser(

            @ModelAttribute User user,

            Model model

    ){



        try {


            // Only allow CUSTOMER and DRIVER

            if(user.getRole() == null ||
                    user.getRole().isEmpty()){


                user.setRole("CUSTOMER");


            }




            if(user.getRole()
                    .equalsIgnoreCase("ADMIN")){


                user.setRole("CUSTOMER");


            }






            userService.saveUser(user);




            return "redirect:/login";



        }


        catch(Exception e){



            model.addAttribute(
                    "error",
                    "Email already exists"
            );



            return "register";


        }



    }



}