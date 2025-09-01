package com.example.tripease.services;

import com.example.tripease.Transformer.CabTransformer;
import com.example.tripease.dto.request.CabRequest;
import com.example.tripease.dto.request.DriverRequest;
import com.example.tripease.dto.response.CabResponse;
import com.example.tripease.exception.DriverNotFoundException;
import com.example.tripease.models.Cab;
import com.example.tripease.models.Driver;
import com.example.tripease.respository.CabRepository;
import com.example.tripease.respository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CabService {

    @Autowired
    DriverRepository driverRepository;
    public CabResponse registerCab(CabRequest cabRequest, int driverId) {
        Optional<Driver> driver = driverRepository.findById(driverId);
        if(driver.isEmpty()){
            throw new DriverNotFoundException("Driver Not Found");
        }
        Driver savedDriver = driver.get();

        Cab cab = CabTransformer.cabRequestToCab(cabRequest);

        savedDriver.setCab(cab);

        Driver returnDriver = driverRepository.save(savedDriver);
        return CabTransformer.cabtoCabResponse(returnDriver.getCab(),returnDriver);
    }
}
