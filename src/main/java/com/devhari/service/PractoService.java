package com.devhari.service;

import com.devhari.dao.AppointmentRepository;
import com.devhari.dao.CustomerRepository;
import com.devhari.dao.PatientRepository;
import com.devhari.dto.PatientAppointmentRequest;
import com.devhari.entity.AppointmentEntity;
import com.devhari.entity.CustomerEntity;
import com.devhari.entity.PatientEntity;
import com.devhari.exception.BusinessException;
import com.devhari.util.AppUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.UUID;

@Service
public class PractoService {

    @Autowired
    private PatientRepository  patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private CustomerRepository customerRepository;


    @Autowired
    @Lazy
    private PractoService self;

    @Transactional
    public String bookAppointment(PatientAppointmentRequest request) {

        //add customer details
        self.addCustomerDetails();
        //add dummy patient details
        self.addDummyPatientDetails();

        //SAVE Patient
        PatientEntity patient = request.getPatient();
        long patientId = patientRepository.save(patient).getPatientId();

        AppointmentEntity appointmentEntity = request.getAppointment();

        //validate user promo
        AppUtils.validatePromoCode(appointmentEntity.getPromoCode());

        appointmentEntity.setPatientId(patientId);
        UUID appointmentId = appointmentRepository.save(appointmentEntity).getAppointmentId();



        return "Hi "+ patient.getName() +
                " Your appointment booked successfully and appointment number is "+ appointmentId.toString();

    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void addCustomerDetails(){
        CustomerEntity customerEntity = new CustomerEntity();
        try {
            customerEntity.setDob(new SimpleDateFormat("dd-MM-yyyy").parse("20-05-1994"));
        } catch (ParseException e) {
            throw new BusinessException(e.getMessage());
        }
        customerEntity.setName("surjeet singh");
        customerEntity.setEmail("surjeetsingh820@gmail.com");
        customerEntity.setPhone("9540270804");
        customerRepository.save(customerEntity);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void addDummyPatientDetails(){
        PatientEntity patientEntity = new PatientEntity();

        patientEntity.setName("dummy name");
        patientEntity.setEmail("surjeetsingh820@gmail.com");
        patientEntity.setGender("Male");
        patientRepository.save(patientEntity);
    }

}
