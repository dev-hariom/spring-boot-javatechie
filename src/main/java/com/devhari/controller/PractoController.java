package com.devhari.controller;

import com.devhari.dto.PatientAppointmentRequest;
import com.devhari.service.PractoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/practo")
public class PractoController {

    @Autowired
    private PractoService practoService;

    @PostMapping("/book")
    public String bookDoctorsAppointment(@RequestBody PatientAppointmentRequest patientAppointmentRequest) {
        return practoService.bookAppointment(patientAppointmentRequest);
    }
}
