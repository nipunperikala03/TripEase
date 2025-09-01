package com.example.tripease.services;

import com.example.tripease.Enum.Gender;
import com.example.tripease.Transformer.CustomerTransformer;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.exception.CustomerNotFoundException;
import com.example.tripease.models.Customer;
import com.example.tripease.respository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    public List<CustomerResponse> getByGender(Gender gender) {
        List<Customer> customer = customerRepository.findByGender(gender);

        List<CustomerResponse> customerResponse = new ArrayList<>();
        for(Customer i:customer){
            customerResponse.add(CustomerTransformer.customerToCustomerResponse(i));
        }
        return customerResponse;
    }

    public CustomerResponse addCustomer(CustomerRequest customerRequest) {

        Customer customer = CustomerTransformer.customerRequestToCustomer(customerRequest);

        Customer savedCustomer = customerRepository.save(customer);
        return CustomerTransformer.customerToCustomerResponse(savedCustomer);
    }

    public CustomerResponse getCustomer(int customerId) {
        Optional<Customer> customer= customerRepository.findById(customerId);
        if(customer.isEmpty()){
            throw new CustomerNotFoundException("Invalid used-id");
        }

        Customer savedCustomer = customer.get();

        return CustomerTransformer.customerToCustomerResponse(savedCustomer);
    }

    public List<CustomerResponse> getByGenderAndAge(Gender gender, int age) {
        List<Customer> customer = customerRepository.findByGenderAndAge(gender,age);
        if(customer.isEmpty()){
                throw new CustomerNotFoundException("Invalid user-id");
        }

        List<CustomerResponse> savedCustomer = new ArrayList<>();
        for(Customer i:customer){
            savedCustomer.add(CustomerTransformer.customerToCustomerResponse(i));
        }
        return savedCustomer;
    }

    public List<CustomerResponse> getByGenderAndAgeGreaterthan(Gender gender, int age) {
        List<Customer> customer = customerRepository.getByGenderAndAgeGreaterthan(gender,age);

        List<CustomerResponse> customerResponse = new ArrayList<>();
        for(Customer i:customer){
            customerResponse.add(CustomerTransformer.customerToCustomerResponse(i));
        }
        return customerResponse;
    }
}
