package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.service.UserService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class UserViewController {



    private final UserService userService;





    public UserViewController(

            UserService userService

    ){

        this.userService = userService;

    }









    // ==========================
    // View Profile
    // ==========================

    @GetMapping("/profile")
    public String profile(

            HttpSession session,

            Model model

    ){



        User user =

                (User) session.getAttribute("loggedUser");





        if(user == null){

            return "redirect:/login";

        }







        model.addAttribute(

                "user",

                user

        );






        return "profile";


    }









    // ==========================
    // Edit Own Profile Page
    // ==========================

    @GetMapping("/profile/edit")
    public String editProfile(

            HttpSession session,

            Model model

    ){



        User user =

                (User) session.getAttribute("loggedUser");





        if(user == null){

            return "redirect:/login";

        }







        model.addAttribute(

                "user",

                user

        );







        return "edit-profile";


    }





}