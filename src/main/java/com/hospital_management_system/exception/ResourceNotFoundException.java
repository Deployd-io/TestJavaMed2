package com.hospital_management_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {
private static final Logger log = LoggerFactory.getLogger(ResourceNotFoundException.class);


    private String resourceName;
    private String fieldName;
    private long fieldValue;




    public ResourceNotFoundException(String resourceName, String fieldName, long fieldValue){
        super(String.format("%s not found with %s: '%s'", resourceName, fieldName,fieldValue));
		log.debug(">>> Entering ResourceNotFoundException(resourceName={},fieldName={},fieldValue={})", resourceName, fieldName, fieldValue);

log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): fieldName → {}", resourceName, fieldName, fieldValue, fieldName);
log.info("ResourceNotFoundException(resourceName,fieldName,fieldValue)={},{},{}): SOC2-AUDIT [CC7.2]: System operation completed", resourceName, fieldName, fieldValue);
log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): resourceName → {}", resourceName, fieldName, fieldValue, resourceName);

        this.resourceName = resourceName;
        this.fieldName = fieldName;
		log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): this.resourceName → {}", resourceName, fieldName, fieldValue, this.resourceName);
        this.fieldValue = fieldValue;
		log.debug("<<< Exiting ResourceNotFoundException(resourceName={},fieldName={},fieldValue={})", resourceName, fieldName, fieldValue);
		log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): this.fieldName → {}", resourceName, fieldName, fieldValue, this.fieldName);
		log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): fieldValue → {}", resourceName, fieldName, fieldValue, fieldValue);
		log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): this.fieldValue → {}", resourceName, fieldName, fieldValue, this.fieldValue);
    }

log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): this.fieldName → {}", resourceName, fieldName, fieldValue, this.fieldName);
log.debug("ResourceNotFoundException(resourceName={},fieldName={},fieldValue={}): fieldValue → {}", resourceName, fieldName, fieldValue, fieldValue);

    public String getResourceName(){
		log.debug(">>> Entering getResourceName()");
		log.info("getResourceName()=null): SOC2-AUDIT [CC7.2]: System operation completed");
		log.debug("<<< Exiting getResourceName()");
        return resourceName;
    }


    public String getFieldName() {
		log.debug(">>> Entering getFieldName()");
		log.debug("<<< Exiting getFieldName()");
        return fieldName;
    }


    public long getFieldValue(){
		log.debug(">>> Entering getFieldValue()");
		log.debug("<<< Exiting getFieldValue()");
        return fieldValue;
    }
}
