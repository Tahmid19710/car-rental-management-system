package com.tahmid.car_rental_system.repository;


import com.tahmid.car_rental_system.entity.CarLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CarLocationRepository extends JpaRepository<CarLocation, Long> {


}