package com.devhari.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    private Integer customer_id;
    private String name;
    private String email;
    private String phone;
    private String dob;
}
