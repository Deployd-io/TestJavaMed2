package com.hospital_management_system.utils;


import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ErrorDetails {
private static final Logger log = LoggerFactory.getLogger(ErrorDetails.class);


    private Date timestamp;
    private String message;
    private String details;


    public ErrorDetails(Date timestamp, String message, String details) {
		log.debug(">>> Entering ErrorDetails(timestamp={},message={},details={})", timestamp, message, details);
        this.timestamp = timestamp;
        this.message = message;
		log.debug("ErrorDetails(timestamp={},message={},details={}): this.timestamp → {}", timestamp, message, details, this.timestamp);
		log.debug("ErrorDetails(timestamp={},message={},details={}): message → {}", timestamp, message, details, message);
		log.debug("ErrorDetails(timestamp={},message={},details={}): this.message → {}", timestamp, message, details, this.message);
        this.details = details;
		log.debug("<<< Exiting ErrorDetails(timestamp={},message={},details={})", timestamp, message, details);
		log.debug("ErrorDetails(timestamp={},message={},details={}): details → {}", timestamp, message, details, details);
		log.debug("ErrorDetails(timestamp={},message={},details={}): this.details → {}", timestamp, message, details, this.details);
		log.debug("ErrorDetails(timestamp={},message={},details={}): timestamp → {}", timestamp, message, details, timestamp);
    }


	log.debug("ErrorDetails(timestamp={},message={},details={}): details → {}", timestamp, message, details, details);
    public Date getTimestamp() {
		log.debug(">>> Entering getTimestamp()");
		log.debug("<<< Exiting getTimestamp()");
        return timestamp;
    }

log.debug("ErrorDetails(timestamp={},message={},details={}): timestamp → {}", timestamp, message, details, timestamp);

    public String getMessage() {
		log.debug(">>> Entering getMessage()");
		log.debug("<<< Exiting getMessage()");
        return message;
    }


    public String getDetails() {
		log.debug(">>> Entering getDetails()");
		log.debug("<<< Exiting getDetails()");
        return details;
    }
}


