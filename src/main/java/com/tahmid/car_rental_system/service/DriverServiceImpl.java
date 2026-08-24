package com.tahmid.car_rental_system.service;


import com.tahmid.car_rental_system.entity.Car;
import com.tahmid.car_rental_system.entity.Booking;


import com.tahmid.car_rental_system.repository.CarRepository;
import com.tahmid.car_rental_system.repository.BookingRepository;


import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class DriverServiceImpl implements DriverService {



    private final CarRepository carRepository;

    private final BookingRepository bookingRepository;





    public DriverServiceImpl(

            CarRepository carRepository,

            BookingRepository bookingRepository

    ){

        this.carRepository = carRepository;

        this.bookingRepository = bookingRepository;

    }









    // Assigned Cars

    @Override
    public List<Car> getAssignedCars(

            Long driverId

    ){


        return carRepository.findByDriverUserId(

                driverId

        );


    }









    // Driver Trips

    @Override
    public List<Booking> getDriverTrips(

            Long driverId

    ){


        return bookingRepository.findByDriverUserId(

                driverId

        );


    }









    // Update Trip Status

    @Override
    public void updateTripStatus(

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





        booking.setStatus(status);





        bookingRepository.save(booking);







        // Update car status

        if(booking.getBookingCars()!=null){



            booking.getBookingCars()

                    .forEach(bookingCar -> {



                        Car car = bookingCar.getCar();



                        if(car != null){



                            if(status.equalsIgnoreCase("COMPLETED")){


                                car.setStatus("AVAILABLE");

                                car.setAvailability(true);


                            }

                            else if(status.equalsIgnoreCase("ONGOING")){


                                car.setStatus("RENTED");

                                car.setAvailability(false);


                            }



                            carRepository.save(car);



                        }



                    });



        }



    }



}