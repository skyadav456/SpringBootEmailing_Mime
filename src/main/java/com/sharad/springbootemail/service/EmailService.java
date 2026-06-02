package com.sharad.springbootemail.service;

import com.sharad.springbootemail.dto.CustomerDto;
import com.sharad.springbootemail.entity.Customer;

public interface EmailService {

    public void sendAccountCreationEmail(Customer customer);
}
