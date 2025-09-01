package com.example.tripease.Transformer;

import com.example.tripease.dto.request.DriverRequest;
import com.example.tripease.dto.response.DriverResponse;
import com.example.tripease.models.Driver;

public class DriverTransformer {


    public static Driver driverRequestToDriver(DriverRequest driverRequest){
        return Driver.builder().name(driverRequest.getName())
                .age(driverRequest.getAge())
                .email(driverRequest.getEmail()).build();
    }

    public static DriverResponse driverToDriverResponse(Driver savedDriver) {
        return DriverResponse.builder()
                .driverId(savedDriver.getDriverId())
                .name(savedDriver.getName())
                .age(savedDriver.getAge())
                .email(savedDriver.getEmail())
                .build();
    }
}
