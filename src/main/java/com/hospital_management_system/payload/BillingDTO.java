package com.hospital_management_system.payload;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Data
public class BillingDTO {
	private static final Logger log = LoggerFactory.getLogger(BillingDTO.class);
    private Long id;
	log.debug(">>> Entering getId()");
    private Long patientId;
	log.debug(">>> Entering getPatientId()");
    private String insuranceProvider;
	log.debug(">>> Entering getInsuranceProvider()");
    private String policyNumber;
	log.debug(">>> Entering getPolicyNumber()");
    private double totalAmount; }
	log.debug(">>> Entering getTotalAmount()");

log.debug(">>> Entering setId(id={})", id);

