package com.hospital_management_system.payload;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Data
public class SignUpDTO {
	private static final Logger log = LoggerFactory.getLogger(SignUpDTO.class);
    private String name;
	log.debug(">>> Entering getName()");
    private String username;
	log.debug(">>> Entering getUsername()");
    private String email;
	log.debug(">>> Entering getEmail()");
    private String password; }
	log.debug(">>> Entering getPassword()");

log.debug(">>> Entering setName(name={})", name);

