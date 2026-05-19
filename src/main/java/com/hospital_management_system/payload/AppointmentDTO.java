package com.hospital_management_system.payload;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Data
public class AppointmentDTO {
	private static final Logger log = LoggerFactory.getLogger(AppointmentDTO.class);
    private String appointmentDate;
	log.debug(">>> Entering getAppointmentDate()");
    private String reasonForVisit;
	log.debug(">>> Entering getReasonForVisit()");
    private Long patientId; }
