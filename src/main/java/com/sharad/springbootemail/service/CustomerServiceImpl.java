package com.sharad.springbootemail.service;
import com.sharad.springbootemail.dto.CustomerDto;
import com.sharad.springbootemail.entity.Customer;
import com.sharad.springbootemail.repository.CustomerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private EmailService emailService;

    @Override
    public CustomerDto createCustomer(CustomerDto customerDto) {

        log.info("creating customer");
        Customer customer = new Customer();
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setAccountNumber(generateAccountNumber());
        customer.setAccountType(customerDto.getAccountType());
        customer.setBranchName(customerDto.getBranchName());
        log.info(" customer created");
        customerRepository.save(customer);
        log.info("customer saved and sending the email..");
        emailService.sendAccountCreationEmail(customer);
        log.info("email send to customer");
        return customerDto;
    }

    private String generateAccountNumber() {
        return UUID.randomUUID().toString()
                .replace("-", "")
                .toUpperCase()
                .substring(0,12);
    }
}
