package com.hospital_management_system.payload;

import lombok.Data;
import java.util.Date;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Data
public class PatientDTO {
	private static final Logger log = LoggerFactory.getLogger(PatientDTO.class);
    private Long id;
	log.debug(">>> Entering getId()");
    private String name;
	log.debug(">>> Entering getName()");
    private String dateOfBirth;
	log.debug(">>> Entering getDateOfBirth()");
    private String gender;
	log.debug(">>> Entering getGender()");
    private MedicalHistoryDTO medicalHistory;
	log.debug(">>> Entering getMedicalHistory()");
    private List<AppointmentDTO> appointments;
	log.debug(">>> Entering getAppointments()");
    private BillingDTO billing; }
	log.debug(">>> Entering getBilling()");

log.debug(">>> Entering setId(id={})", id);

