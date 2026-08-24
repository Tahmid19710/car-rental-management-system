package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.BookingService;
import com.tahmid.car_rental_system.service.UserService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;


import java.util.List;



@Controller
public class BookingViewController {



    private final BookingService bookingService;

    private final UserService userService;





    public BookingViewController(

            BookingService bookingService,

            UserService userService

    ){

        this.bookingService = bookingService;

        this.userService = userService;

    }









    // =====================================
    // ADMIN BOOKING LIST
    // /admin/bookings
    // /bookings (backup)
    // =====================================


    @GetMapping({
            "/admin/bookings",
            "/bookings"
    })

    public String bookingPage(

            @RequestParam(required = false) String keyword,

            @RequestParam(required = false) String status,

            Model model,

            HttpSession session

    ){



        User user =

                (User) session.getAttribute("loggedUser");





        if(user == null){

            return "redirect:/login";

        }





        List<Booking> bookings;





        if(keyword != null && !keyword.isEmpty()){


            bookings = bookingService.searchBookings(keyword);


        }

        else if(status != null && !status.isEmpty()){


            bookings = bookingService.getBookingsByStatus(status);


        }

        else{


            bookings = bookingService.getAllBookings();


        }








        List<User> drivers =

                userService.getAllUsers()

                        .stream()

                        .filter(u ->

                                u.getRole()!=null &&

                                        u.getRole()
                                                .equalsIgnoreCase("DRIVER")

                        )

                        .toList();








        model.addAttribute(

                "bookings",

                bookings

        );





        model.addAttribute(

                "drivers",

                drivers

        );





        model.addAttribute(

                "keyword",

                keyword

        );





        model.addAttribute(

                "status",

                status

        );





        return "bookings";


    }









    // =====================================
    // BOOKING DETAILS
    // CUSTOMER + ADMIN
    // =====================================


    @GetMapping("/bookings/details/{id}")

    public String bookingDetails(

            @PathVariable Long id,

            Model model,

            HttpSession session

    ){



        User user =

                (User) session.getAttribute("loggedUser");





        if(user == null){

            return "redirect:/login";

        }







        Booking booking =

                bookingService.getBookingById(id);








        model.addAttribute(

                "booking",

                booking

        );







        return "booking-details";


    }









    // =====================================
    // ASSIGN DRIVER
    // =====================================


    @PostMapping("/bookings/assign-driver")

    public String assignDriver(

            @RequestParam Long bookingId,

            @RequestParam Long driverId

    ){



        bookingService.assignDriver(

                bookingId,

                driverId

        );





        return "redirect:/admin/bookings";


    }









    // =====================================
    // UPDATE STATUS
    // =====================================


    @PostMapping("/bookings/update-status")

    public String updateStatus(

            @RequestParam Long bookingId,

            @RequestParam String status

    ){



        bookingService.updateBookingStatus(

                bookingId,

                status

        );





        return "redirect:/admin/bookings";


    }









    // =====================================
    // DELETE BOOKING
    // =====================================


    @GetMapping("/bookings/delete/{id}")

    public String deleteBooking(

            @PathVariable Long id

    ){



        bookingService.deleteBooking(id);





        return "redirect:/admin/bookings";


    }



}