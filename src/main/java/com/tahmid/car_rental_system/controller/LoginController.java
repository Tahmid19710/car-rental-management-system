package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.service.UserService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;



@Controller
public class LoginController {



    private final UserService userService;





    public LoginController(

            UserService userService

    ){

        this.userService = userService;

    }









    // ==========================
    // Show Login Page
    // ==========================

    @GetMapping("/login")
    public String loginPage(){


        return "login";


    }









    // ==========================
    // Process Login
    // ==========================

    @PostMapping("/login")
    public String login(

            @RequestParam String email,

            @RequestParam String password,

            HttpSession session,

            Model model

    ){



        try {



            User user = userService.login(

                    email,

                    password

            );







            // Store logged user

            session.setAttribute(

                    "loggedUser",

                    user

            );









            // Role Based Redirect


            if(user.getRole() != null &&

                    user.getRole()
                            .equalsIgnoreCase("ADMIN")){


                return "redirect:/admin";


            }







            else if(user.getRole() != null &&

                    user.getRole()
                            .equalsIgnoreCase("CUSTOMER")){


                return "redirect:/customer";


            }







            else if(user.getRole() != null &&

                    user.getRole()
                            .equalsIgnoreCase("DRIVER")){


                return "redirect:/driver";


            }







            else{


                return "redirect:/";


            }






        }


        catch(Exception e){



            model.addAttribute(

                    "error",

                    "❌ Invalid email or password. Please try again."

            );



            return "login";


        }



    }









    // ==========================
    // Logout
    // ==========================

    @GetMapping("/logout")
    public String logout(

            HttpSession session

    ){



        session.invalidate();



        return "redirect:/login";


    }



}