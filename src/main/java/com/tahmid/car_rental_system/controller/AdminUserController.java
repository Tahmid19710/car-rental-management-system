package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.User;
import com.tahmid.car_rental_system.service.UserService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;



import java.util.List;



@Controller
public class AdminUserController {



    private final UserService userService;





    public AdminUserController(

            UserService userService

    ){

        this.userService = userService;

    }









    // ==========================
    // Show All Users
    // Search + Filter
    // ==========================


    @GetMapping("/admin/users")
    public String usersPage(

            @RequestParam(required = false) String keyword,

            @RequestParam(required = false) String role,

            HttpSession session,

            Model model

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        // Admin Check

        if(admin == null ||

                admin.getRole() == null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }









        List<User> users;





        // Search

        if(keyword != null &&

                !keyword.isEmpty()){



            users =

                    userService.searchUsers(keyword);



        }





        // Role Filter

        else if(role != null &&

                !role.isEmpty()){



            users =

                    userService.getUsersByRole(role);



        }





        // All Users

        else {



            users =

                    userService.getAllUsers();


        }









        model.addAttribute(

                "users",

                users

        );





        model.addAttribute(

                "keyword",

                keyword

        );





        model.addAttribute(

                "role",

                role

        );







        return "admin-users";


    }









    // ==========================
    // Delete User
    // ==========================


    @GetMapping("/admin/users/delete/{id}")
    public String deleteUser(

            @PathVariable Long id,

            HttpSession session

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        if(admin == null ||

                admin.getRole() == null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }







        userService.deleteUser(id);






        return "redirect:/admin/users";


    }









    // ==========================
    // Open Add User Page
    // ==========================


    @GetMapping("/admin/users/add")
    public String addUserPage(

            Model model,

            HttpSession session

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        if(admin == null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }






        model.addAttribute(

                "user",

                new User()

        );





        return "add-user";


    }









    // ==========================
    // Save User From Admin
    // ==========================


    @PostMapping("/admin/users/save")
    public String saveUser(

            @ModelAttribute User user,

            HttpSession session

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        if(admin == null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }







        userService.saveUser(user);







        return "redirect:/admin/users";


    }









    // ==========================
    // Open Edit User Page
    // ==========================


    @GetMapping("/admin/users/edit/{id}")
    public String editUserPage(

            @PathVariable Long id,

            Model model,

            HttpSession session

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        if(admin == null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }







        model.addAttribute(

                "user",

                userService.getUserById(id)

        );






        return "add-user";


    }









    // ==========================
    // Update User
    // ==========================


    @PostMapping("/admin/users/update")
    public String updateUser(

            @ModelAttribute User user,

            HttpSession session

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        if(admin == null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }







        userService.updateProfile(

                user.getUserId(),

                user

        );







        return "redirect:/admin/users";


    }



}