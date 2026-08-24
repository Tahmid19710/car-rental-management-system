package com.tahmid.car_rental_system.controller;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.Payment;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.service.BookingService;
import com.tahmid.car_rental_system.service.PaymentService;


import jakarta.servlet.http.HttpSession;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import org.springframework.web.bind.annotation.*;



@Controller
public class PaymentViewController {



    private final PaymentService paymentService;

    private final BookingService bookingService;





    public PaymentViewController(

            PaymentService paymentService,

            BookingService bookingService

    ){

        this.paymentService = paymentService;

        this.bookingService = bookingService;

    }









    // =====================================
    // CUSTOMER ADD PAYMENT PAGE
    // =====================================


    @GetMapping("/payments/add/{bookingId}")

    public String addPaymentPage(

            @PathVariable Long bookingId,

            Model model,

            HttpSession session

    ){



        User customer =

                (User) session.getAttribute("loggedUser");





        if(customer == null){

            return "redirect:/login";

        }






        Booking booking =

                bookingService.getBookingById(bookingId);





        if(booking == null){

            return "redirect:/customer";

        }







        Payment payment = new Payment();



        payment.setBooking(booking);



        payment.setTotalAmount(

                booking.getTotalAmount()

        );



        payment.setPaidAmount(0.0);



        payment.setDueAmount(

                booking.getDueAmount()

        );



        payment.setPaymentType(

                "ADVANCE"

        );



        payment.setStatus(

                "PENDING"

        );







        model.addAttribute(

                "payment",

                payment

        );





        model.addAttribute(

                "booking",

                booking

        );





        model.addAttribute(

                "bookingId",

                bookingId

        );





        return "add-payment";


    }









    // =====================================
    // SAVE PAYMENT
    // =====================================


    @PostMapping("/payments/save")

    public String savePayment(

            @ModelAttribute Payment payment,

            @RequestParam Long bookingId,

            HttpSession session

    ){



        User customer =

                (User) session.getAttribute("loggedUser");





        if(customer == null){

            return "redirect:/login";

        }







        paymentService.createPayment(

                payment,

                bookingId,

                customer.getUserId()

        );






        return "redirect:/customer/payments";


    }









    // =====================================
    // CUSTOMER PAYMENT HISTORY
    // =====================================


    @GetMapping("/customer/payments")

    public String customerPayments(

            Model model,

            HttpSession session

    ){



        User customer =

                (User) session.getAttribute("loggedUser");





        if(customer == null){

            return "redirect:/login";

        }







        model.addAttribute(

                "payments",

                paymentService.getCustomerPayments(

                        customer.getUserId()

                )

        );






        model.addAttribute(

                "customer",

                customer

        );






        return "customer-payments";


    }









    // =====================================
    // ADMIN PAYMENT MANAGEMENT
    // =====================================


    @GetMapping("/payments")

    public String adminPayments(

            Model model,

            HttpSession session

    ){



        User admin =

                (User) session.getAttribute("loggedUser");





        if(admin == null ||

                admin.getRole()==null ||

                !admin.getRole()
                        .equalsIgnoreCase("ADMIN")){


            return "redirect:/login";

        }






        model.addAttribute(

                "payments",

                paymentService.getAllPayments()

        );







        model.addAttribute(

                "admin",

                admin

        );







        return "payments";


    }









    // Backup URL

    @GetMapping("/admin/payments")

    public String adminPaymentsBackup(

            Model model,

            HttpSession session

    ){



        return adminPayments(model,session);


    }









    // =====================================
    // DELETE PAYMENT
    // =====================================


    @GetMapping("/payments/delete/{id}")

    public String deletePayment(

            @PathVariable Long id

    ){



        paymentService.deletePayment(id);



        return "redirect:/payments";


    }



}