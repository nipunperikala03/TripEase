package com.example.tripease.dto.response;

import com.example.tripease.Enum.TripStatus;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class BookingResponse {

    private String pickup;

    private String destination;

    private double tripDistanceInKm;

    TripStatus tripStatus;

    private double billAmount;

    private Date bookedAt;

    private Date lastUpdated;

    private CustomerResponse customer;

   private CabResponse cab;
}
