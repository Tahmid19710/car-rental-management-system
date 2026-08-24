package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.service.UserService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;



@Controller
public class CustomerProfileController {



    private final UserService userService;





    public CustomerProfileController(

            UserService userService

    ){

        this.userService = userService;

    }









    // ==========================
    // Open Customer Profile Page
    // ==========================


    @GetMapping("/customer/profile")
    public String profilePage(

            HttpSession session,

            Model model

    ){



        User customer =

                getCustomer(session);





        if(customer == null){

            return "redirect:/login";

        }







        model.addAttribute(

                "customer",

                customer

        );







        return "customer-profile";


    }









    // ==========================
    // Update Customer Profile
    // ==========================


    @PostMapping("/customer/profile/update")
    public String updateProfile(

            @ModelAttribute User user,

            HttpSession session

    ){



        User customer =

                getCustomer(session);





        if(customer == null){

            return "redirect:/login";

        }







        User updatedUser =

                userService.updateProfile(

                        customer.getUserId(),

                        user

                );








        // Update session data

        session.setAttribute(

                "loggedUser",

                updatedUser

        );








        return "redirect:/customer/profile";


    }









    // ==========================
    // Change Password
    // ==========================


    @PostMapping("/customer/password/change")
    public String changePassword(

            @RequestParam String password,

            HttpSession session

    ){



        User customer =

                getCustomer(session);





        if(customer == null){

            return "redirect:/login";

        }







        userService.changePassword(

                customer.getUserId(),

                password

        );








        return "redirect:/customer/profile";


    }









    // ==========================
    // Customer Validation
    // ==========================


    private User getCustomer(

            HttpSession session

    ){



        User user =

                (User) session.getAttribute("loggedUser");







        if(user == null){

            return null;

        }







        if(user.getRole() == null ||

                !user.getRole()
                        .equalsIgnoreCase("CUSTOMER")){


            return null;

        }







        return user;


    }



}