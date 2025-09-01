package com.example.tripease.services;

import com.example.tripease.Transformer.BookingTransformer;
import com.example.tripease.dto.request.BookingRequest;
import com.example.tripease.dto.response.BookingResponse;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.exception.CabNotFoundException;
import com.example.tripease.exception.CustomerNotFoundException;
import com.example.tripease.models.Booking;
import com.example.tripease.models.Cab;
import com.example.tripease.models.Customer;
import com.example.tripease.models.Driver;
import com.example.tripease.respository.BookingRepository;
import com.example.tripease.respository.CabRepository;
import com.example.tripease.respository.CustomerRepository;
import com.example.tripease.respository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    CabRepository cabRepository;

    @Autowired
    DriverRepository driverRepository;

    @Autowired
    JavaMailSender javaMailSender;

    public BookingResponse bookCab(BookingRequest bookingRequest, int customerId) {
        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Customer Not Found!");
        }
        Customer customer = optionalCustomer.get();

        Cab availableCab = cabRepository.cabAvailable();
        if(availableCab==null){
            throw new CabNotFoundException("Cab Not Found");
        }
        Booking booking = BookingTransformer.bookingRequestToBooking(bookingRequest,availableCab.getPerKmRate());
        Booking savedBooking = bookingRepository.save(booking);
        availableCab.setAvailable(false);
        customer.getBooking().add(savedBooking);

        Driver driver = driverRepository.getDriverByCabId(availableCab.getCabId());
        driver.getBooking().add(savedBooking);
        booking.setLastUpdated(new Date());
        Customer savedCustomer = customerRepository.save(customer);
        Driver savedDriver = driverRepository.save(driver);

        sendEmail(savedCustomer);
        return BookingTransformer.bookingToBookingResponse(savedBooking,availableCab,savedCustomer,savedDriver);
                //Booking booking, Cab cab, Customer customer, Driver driver
    }
    private void sendEmail(Customer customer){
        String message = "Hello " + customer.getName() +".Your Cab has been booked successfully." ;
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom("tripease09@gmail.com");
        simpleMailMessage.setTo(customer.getEmail());
        simpleMailMessage.setSubject("Cab Booked!");
        simpleMailMessage.setText(message);
        javaMailSender.send(simpleMailMessage);
    }
}
