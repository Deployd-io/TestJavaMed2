package com.hospital_management_system.payload;

import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Data
public class LoginDTO {
	private static final Logger log = LoggerFactory.getLogger(LoginDTO.class);
    private String usernameOrEmail;
	log.debug(">>> Entering getUsernameOrEmail()");
    private String password; }
	log.debug(">>> Entering getPassword()");

log.debug(">>> Entering setUsernameOrEmail(usernameOrEmail={})", usernameOrEmail);

