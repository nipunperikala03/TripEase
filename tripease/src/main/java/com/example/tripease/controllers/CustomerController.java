package com.example.tripease.controllers;

import com.example.tripease.Enum.Gender;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.models.Customer;
import com.example.tripease.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest customerrequest){
        return customerService.addCustomer(customerrequest);
    }

    @GetMapping("/get/customer-id/{id}")
    public CustomerResponse getCustomer(@PathVariable("id") int customerId){

        return customerService.getCustomer(customerId);
    }

    @GetMapping("/get/gender/{gender}")
    public List<CustomerResponse> getByGender(@PathVariable("gender") Gender gender){
       return customerService.getByGender(gender);
    }

    @GetMapping("/get/getByGenderAndAge")
    public List<CustomerResponse> getByGenderAndAge(@RequestParam("gender") Gender gender,@RequestParam("age") int age){
        return customerService.getByGenderAndAge(gender,age);
    }

    @GetMapping("/get/getByGenderAndAgeGreaterthan")
    public List<CustomerResponse> getByGenderAndAgeGreaterthan(@RequestParam("gender") Gender gender,@RequestParam("age") int age){
        return customerService.getByGenderAndAgeGreaterthan(gender,age);
    }
}
