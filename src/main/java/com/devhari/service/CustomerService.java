package com.devhari.service;

import com.devhari.dao.CustomerRepository;
import com.devhari.dto.CustomerDTO;
import com.devhari.entity.CustomerEntity;
import com.devhari.util.AppUtils;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile(value = {"dev", "stg", "prod"})
public class CustomerService {

    @Autowired
    private CustomerRepository repo;

    @Value("${application.message}")
    private String message;

    @PostConstruct
    public void init(){
        System.out.println("*************"+message);
    }

    public List<CustomerEntity> addNewCustomer(List<CustomerEntity> customerList){
        return repo.saveAll(customerList);
    }

    public List<CustomerDTO> getAllCustomers(){
        return repo.findAll().stream().map(customerEntity ->
                        new CustomerDTO(customerEntity.getCustomer_id(), customerEntity.getName(), customerEntity.getEmail(), customerEntity.getPhone(), AppUtils.getDateString(customerEntity.getDob())))
                .toList();
    }

}
