package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Booking;
import com.tahmid.car_rental_system.entity.Payment;
import com.tahmid.car_rental_system.entity.PaymentBooking;


import com.tahmid.car_rental_system.repository.BookingRepository;
import com.tahmid.car_rental_system.repository.PaymentBookingRepository;
import com.tahmid.car_rental_system.repository.PaymentRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class PaymentBookingServiceImpl implements PaymentBookingService {



    private final PaymentBookingRepository paymentBookingRepository;

    private final PaymentRepository paymentRepository;

    private final BookingRepository bookingRepository;



    public PaymentBookingServiceImpl(
            PaymentBookingRepository paymentBookingRepository,
            PaymentRepository paymentRepository,
            BookingRepository bookingRepository
    ){

        this.paymentBookingRepository = paymentBookingRepository;
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;

    }



    @Override
    public PaymentBooking addPaymentToBooking(
            PaymentBooking paymentBooking,
            Long paymentId,
            Long bookingId
    ){


        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(
                        () -> new RuntimeException("Payment not found")
                );


        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(
                        () -> new RuntimeException("Booking not found")
                );



        paymentBooking.setPayment(payment);

        paymentBooking.setBooking(booking);



        return paymentBookingRepository.save(paymentBooking);

    }




    @Override
    public List<PaymentBooking> getAllPaymentBookings(){

        return paymentBookingRepository.findAll();

    }


}