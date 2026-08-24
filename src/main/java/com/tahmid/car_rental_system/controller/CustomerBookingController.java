package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.BookingService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;



import java.util.List;



@Controller
public class CustomerBookingController {



    private final BookingService bookingService;





    public CustomerBookingController(

            BookingService bookingService

    ){


        this.bookingService = bookingService;


    }









    // =====================================
    // CUSTOMER BOOKING LIST
    // =====================================


    @GetMapping("/customer/bookings")

    public String customerBookings(

            HttpSession session,

            Model model

    ){



        User customer = getCustomer(session);






        if(customer == null){


            return "redirect:/login";


        }









        List<Booking> bookings =

                bookingService.getBookingsByCustomer(

                        customer.getUserId()

                );









        model.addAttribute(

                "customer",

                customer

        );









        model.addAttribute(

                "bookings",

                bookings

        );









        return "customer-bookings";


    }









    // =====================================
    // CANCEL BOOKING
    // =====================================


    @GetMapping("/customer/bookings/cancel/{id}")

    public String cancelBooking(

            @PathVariable Long id,

            HttpSession session

    ){



        User customer = getCustomer(session);






        if(customer == null){


            return "redirect:/login";


        }









        Booking booking =

                bookingService.getBookingById(id);









        if(booking != null &&

                booking.getCustomer() != null &&

                booking.getCustomer()
                        .getUserId()
                        .equals(customer.getUserId())){









            if(booking.getStatus() != null &&

                    booking.getStatus()

                            .equalsIgnoreCase("PENDING")){







                bookingService.updateBookingStatus(

                        id,

                        "CANCELLED"

                );



            }



        }









        return "redirect:/customer/bookings";


    }









    // =====================================
    // CUSTOMER SESSION CHECK
    // =====================================


    private User getCustomer(

            HttpSession session

    ){



        User user =

                (User) session.getAttribute(

                        "loggedUser"

                );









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