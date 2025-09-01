package com.example.tripease.respository;

import com.example.tripease.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Integer>{

}
