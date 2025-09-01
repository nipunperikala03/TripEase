package com.example.tripease.models;

import com.example.tripease.Enum.TripStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;
    private String pickup;
    private String destination;
    private double tripDistanceInKm;
    @Enumerated(value = EnumType.STRING)
    TripStatus tripStatus;
    private double billAmount;
    @CreationTimestamp
    private Date bookedAt;
    @CreationTimestamp
    private Date lastUpdated;
}
