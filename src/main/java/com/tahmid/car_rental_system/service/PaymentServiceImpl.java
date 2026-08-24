package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.BookingCar;
import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.Payment;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.repository.BookingCarRepository;
import com.tahmid.car_rental_system.repository.BookingRepository;
import com.tahmid.car_rental_system.repository.CarRepository;
import com.tahmid.car_rental_system.repository.PaymentRepository;
import com.tahmid.car_rental_system.repository.UserRepository;


import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;



@Service
public class PaymentServiceImpl implements PaymentService {



    private final PaymentRepository paymentRepository;

    private final UserRepository userRepository;

    private final BookingRepository bookingRepository;

    private final BookingCarRepository bookingCarRepository;

    private final CarRepository carRepository;






    public PaymentServiceImpl(

            PaymentRepository paymentRepository,

            UserRepository userRepository,

            BookingRepository bookingRepository,

            BookingCarRepository bookingCarRepository,

            CarRepository carRepository

    ){


        this.paymentRepository = paymentRepository;

        this.userRepository = userRepository;

        this.bookingRepository = bookingRepository;

        this.bookingCarRepository = bookingCarRepository;

        this.carRepository = carRepository;


    }









    // =====================================
    // CREATE PAYMENT
    // =====================================


    @Override
    public Payment createPayment(

            Payment payment,

            Long bookingId,

            Long customerId

    ){



        Booking booking =

                bookingRepository.findById(bookingId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Booking not found"
                                )

                        );







        User customer =

                userRepository.findById(customerId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Customer not found"
                                )

                        );








        payment.setBooking(booking);

        payment.setCustomer(customer);









        // Generate transaction ID


        if(payment.getTransactionId()==null ||

                payment.getTransactionId().isEmpty()){


            payment.setTransactionId(

                    "TXN-" + System.currentTimeMillis()

            );


        }









        payment.setPaidAt(

                LocalDateTime.now()

        );









        // ===============================
        // Amount Calculation
        // ===============================



        Double total = booking.getTotalAmount();




        if(total == null){

            total = 0.0;

        }









        Double previousPaid =

                booking.getPaidAmount();





        if(previousPaid == null){

            previousPaid = 0.0;

        }









        Double currentPaid =

                payment.getPaidAmount();





        if(currentPaid == null){

            currentPaid = 0.0;

        }









        if(currentPaid < 0){

            currentPaid = 0.0;

        }








        Double remainingBeforePayment =

                total - previousPaid;









        // Prevent extra payment


        if(currentPaid > remainingBeforePayment){


            currentPaid = remainingBeforePayment;


        }









        Double finalPaid =

                previousPaid + currentPaid;







        Double due =

                total - finalPaid;









        if(due < 0){

            due = 0.0;

        }









        // Save transaction information


        payment.setTotalAmount(

                total

        );





        payment.setPaidAmount(

                currentPaid

        );





        payment.setDueAmount(

                due

        );









        // ===============================
        // Payment Status
        // ===============================



        if(finalPaid <= 0){


            payment.setStatus(

                    "PENDING"

            );


        }

        else if(finalPaid < total){


            payment.setStatus(

                    "PARTIAL"

            );


        }

        else{


            payment.setStatus(

                    "PAID"

            );


        }









        // Update booking payment


        booking.setPaidAmount(

                finalPaid

        );





        booking.setDueAmount(

                due

        );









        // ===============================
        // Full Payment Confirmation
        // ===============================


        if(payment.getStatus()

                .equalsIgnoreCase("PAID")){





            booking.setStatus(

                    "CONFIRMED"

            );







            List<BookingCar> bookingCars =


                    bookingCarRepository

                            .findByBookingBookingId(

                                    bookingId

                            );








            for(BookingCar bookingCar : bookingCars){





                Car car =

                        bookingCar.getCar();







                if(car != null){



                    car.setAvailability(

                            false

                    );



                    car.setStatus(

                            "RENTED"

                    );



                    carRepository.save(

                            car

                    );


                }








                bookingCar.setStatus(

                        "CONFIRMED"

                );





                bookingCarRepository.save(

                        bookingCar

                );



            }




        }







        else if(payment.getStatus()

                .equalsIgnoreCase("PARTIAL")){



            booking.setStatus(

                    "PENDING"

            );


        }









        bookingRepository.save(

                booking

        );









        return paymentRepository.save(

                payment

        );


    }









    // =====================================
    // GET ALL PAYMENTS
    // =====================================


    @Override
    public List<Payment> getAllPayments(){


        return paymentRepository.findAll();


    }









    // =====================================
    // GET PAYMENT BY ID
    // =====================================


    @Override
    public Payment getPaymentById(Long id){


        return paymentRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "Payment not found"
                        )

                );


    }









    // =====================================
    // CUSTOMER PAYMENTS
    // =====================================


    @Override
    public List<Payment> getCustomerPayments(

            Long customerId

    ){


        return paymentRepository

                .findByCustomerUserId(

                        customerId

                );


    }









    // =====================================
    // BOOKING PAYMENTS
    // =====================================


    @Override
    public List<Payment> getBookingPayments(

            Long bookingId

    ){


        return paymentRepository

                .findByBookingBookingId(

                        bookingId

                );


    }









    // =====================================
    // STATUS FILTER
    // =====================================


    @Override
    public List<Payment> getPaymentsByStatus(

            String status

    ){


        return paymentRepository

                .findByStatus(status);


    }









    // =====================================
    // SEARCH
    // =====================================


    @Override
    public List<Payment> searchPayments(

            String keyword

    ){


        return paymentRepository

                .findByTransactionIdContainingIgnoreCase(

                        keyword

                );


    }









    // =====================================
    // DELETE PAYMENT
    // =====================================


    @Override
    public void deletePayment(Long id){



        Payment payment =

                paymentRepository.findById(id)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Payment not found"
                                )

                        );





        paymentRepository.delete(

                payment

        );


    }



}