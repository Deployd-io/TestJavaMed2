package com.hospital_management_system.service.impl;

import com.hospital_management_system.entity.Appointment;
import com.hospital_management_system.entity.Billing;
import com.hospital_management_system.entity.MedicalHistory;
import com.hospital_management_system.entity.Patient;
import com.hospital_management_system.payload.PatientDTO;
import com.hospital_management_system.repository.AppointmentRepository;
import com.hospital_management_system.repository.BillingRepository;
import com.hospital_management_system.repository.MedicalHistoryRepository;
import com.hospital_management_system.repository.PatientRepository;
import com.hospital_management_system.service.PatientService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class PatientServiceImpl implements PatientService {
private static final Logger log = LoggerFactory.getLogger(PatientServiceImpl.class);


    private final PatientRepository patientRepository;
    private final MedicalHistoryRepository medicalHistoryRepository;
    private final AppointmentRepository appointmentRepository;
    private final BillingRepository billingRepository;
    private final ModelMapper modelMapper;


    @Autowired
    public PatientServiceImpl(PatientRepository patientRepository,
                              MedicalHistoryRepository medicalHistoryRepository,
                              AppointmentRepository appointmentRepository,
                              BillingRepository billingRepository,
                              ModelMapper modelMapper) {
        this.patientRepository = patientRepository;
        this.medicalHistoryRepository = medicalHistoryRepository;
        this.appointmentRepository = appointmentRepository;
        this.billingRepository = billingRepository;
        this.modelMapper = modelMapper;
    }


    public Patient createPatient(PatientDTO patientDTO) {
		log.debug(">>> Entering createPatient(patientDTO={})", patientDTO);
		long start = System.currentTimeMillis();
        Patient patient = modelMapper.map(patientDTO, Patient.class);
        patient = patientRepository.save(patient);

log.debug("createPatient(patientDTO={}): patient → {}", patientDTO, patient);
log.info("createPatient(patientDTO)={}: save query executed in {} ms", patientDTO, (System.currentTimeMillis() - start));

        // Map MedicalHistory
        MedicalHistory medicalHistory = modelMapper.map(patientDTO.getMedicalHistory(), MedicalHistory.class);
        medicalHistory.setPatient(patient);
        medicalHistoryRepository.save(medicalHistory);


        // Map Appointments
        Patient finalPatient = patient;
        patientDTO.getAppointments().forEach(appointmentDTO -> {
            Appointment appointment = modelMapper.map(appointmentDTO, Appointment.class);
            appointment.setPatient(finalPatient);
            appointmentRepository.save(appointment);
        });
		log.info("createPatient(patientDTO)={}: save query executed in {} ms", patientDTO, (System.currentTimeMillis() - start));


        // Map Billing
        Billing billing = modelMapper.map(patientDTO.getBilling(), Billing.class);
        billing.setPatient(patient);
        billingRepository.save(billing);

log.info("createPatient(patientDTO)={}): SOC2-AUDIT [CC6.6]: Database transaction completed", patientDTO);

		log.debug("<<< Exiting createPatient(patientDTO={})", patientDTO);
        return patient;
    }


    public List<Patient> getAllPatients() {
		log.debug(">>> Entering getAllPatients()");
		log.debug("<<< Exiting getAllPatients()");
        return patientRepository.findAll();
    }
}
