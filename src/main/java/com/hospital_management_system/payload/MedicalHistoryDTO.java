package com.hospital_management_system.payload;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Data
public class MedicalHistoryDTO {
	private static final Logger log = LoggerFactory.getLogger(MedicalHistoryDTO.class);
    private Long patientId;
	log.debug(">>> Entering getPatientId()");
    private String allergies;
	log.debug(">>> Entering getAllergies()");
    private String previousIllnesses;
	log.debug(">>> Entering getPreviousIllnesses()");
    private String currentMedications;}
