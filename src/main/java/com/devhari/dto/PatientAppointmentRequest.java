package com.devhari.dto;

import com.devhari.entity.AppointmentEntity;
import com.devhari.entity.PatientEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientAppointmentRequest {

    private PatientEntity patient;
    private AppointmentEntity appointment;
}
