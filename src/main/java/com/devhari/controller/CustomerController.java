package com.devhari.controller;

import com.devhari.dto.CustomerDTO;
import com.devhari.entity.CustomerEntity;
import com.devhari.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/customers")
@RestController
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PostMapping
    public List<CustomerEntity> addCustomer(@RequestBody List<CustomerEntity> customers){
      return service.addNewCustomer(customers);
    }

    @GetMapping
    public List<CustomerDTO> findAllCustomers(){
        return service.getAllCustomers();
    }


}
