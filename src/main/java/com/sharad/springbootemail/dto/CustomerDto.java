package com.sharad.springbootemail.dto;

import lombok.Data;

@Data
public class CustomerDto {
    private String name;
    private String accountType;
    private String email;
    private String branchName;
}
