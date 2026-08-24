package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.User;


import com.tahmid.car_rental_system.repository.BookingRepository;
import com.tahmid.car_rental_system.repository.UserRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class BookingServiceImpl implements BookingService {



    private final BookingRepository bookingRepository;

    private final UserRepository userRepository;






    public BookingServiceImpl(

            BookingRepository bookingRepository,

            UserRepository userRepository

    ){


        this.bookingRepository = bookingRepository;

        this.userRepository = userRepository;


    }









    // =====================================
    // CREATE BOOKING
    // =====================================


    @Override
    public Booking createBooking(

            Booking booking,

            Long customerId

    ){



        User customer =

                userRepository.findById(customerId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Customer not found"
                                )

                        );







        booking.setCustomer(

                customer

        );








        if(booking.getStatus()==null){


            booking.setStatus(

                    "PENDING"

            );


        }









        if(booking.getTotalAmount()==null){


            booking.setTotalAmount(

                    0.0

            );


        }








        if(booking.getPaidAmount()==null){


            booking.setPaidAmount(

                    0.0

            );


        }









        Double due =

                booking.getTotalAmount()

                        -

                        booking.getPaidAmount();







        if(due < 0){


            due = 0.0;


        }








        booking.setDueAmount(

                due

        );









        return bookingRepository.save(

                booking

        );


    }









    // =====================================
    // GET ALL BOOKINGS
    // =====================================


    @Override
    public List<Booking> getAllBookings(){


        return bookingRepository.findAll();


    }









    // =====================================
    // GET BOOKING BY ID
    // =====================================


    @Override
    public Booking getBookingById(

            Long id

    ){



        return bookingRepository.findById(id)

                .orElseThrow(

                        () -> new RuntimeException(
                                "Booking not found"
                        )

                );


    }









    // =====================================
    // CUSTOMER BOOKINGS
    // =====================================


    @Override
    public List<Booking> getBookingsByCustomer(

            Long customerId

    ){



        return bookingRepository

                .findByCustomerUserId(

                        customerId

                );


    }









    // =====================================
    // SAVE BOOKING
    // =====================================


    @Override
    public Booking saveBooking(

            Booking booking

    ){



        if(booking.getStatus()==null){


            booking.setStatus(

                    "PENDING"

            );


        }








        if(booking.getTotalAmount()==null){


            booking.setTotalAmount(

                    0.0

            );


        }








        if(booking.getPaidAmount()==null){


            booking.setPaidAmount(

                    0.0

            );


        }









        Double paid =

                booking.getPaidAmount();







        if(paid < 0){


            paid = 0.0;


        }







        if(paid > booking.getTotalAmount()){


            paid = booking.getTotalAmount();


        }








        booking.setPaidAmount(

                paid

        );









        Double due =

                booking.getTotalAmount()

                        -

                        paid;







        if(due < 0){


            due = 0.0;


        }








        booking.setDueAmount(

                due

        );









        return bookingRepository.save(

                booking

        );


    }









    // =====================================
    // ASSIGN DRIVER
    // =====================================


    @Override
    public void assignDriver(

            Long bookingId,

            Long driverId

    ){



        Booking booking =

                bookingRepository.findById(bookingId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Booking not found"
                                )

                        );








        User driver =

                userRepository.findById(driverId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Driver not found"
                                )

                        );








        booking.setDriver(

                driver

        );








        bookingRepository.save(

                booking

        );


    }









    // =====================================
    // UPDATE STATUS
    // =====================================


    @Override
    public void updateBookingStatus(

            Long bookingId,

            String status

    ){



        Booking booking =

                bookingRepository.findById(bookingId)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Booking not found"
                                )

                        );







        booking.setStatus(

                status

        );








        bookingRepository.save(

                booking

        );


    }









    // =====================================
    // DELETE BOOKING
    // =====================================


    @Override
    public void deleteBooking(

            Long id

    ){



        Booking booking =

                bookingRepository.findById(id)

                        .orElseThrow(

                                () -> new RuntimeException(
                                        "Booking not found"
                                )

                        );






        bookingRepository.delete(

                booking

        );


    }









    // =====================================
    // FILTER STATUS
    // =====================================


    @Override
    public List<Booking> getBookingsByStatus(

            String status

    ){



        return bookingRepository

                .findByStatus(

                        status

                );


    }









    // =====================================
    // SEARCH BOOKING CODE
    // =====================================


    @Override
    public List<Booking> searchBookings(

            String keyword

    ){



        return bookingRepository

                .findByBookingCodeContainingIgnoreCase(

                        keyword

                );


    }



}