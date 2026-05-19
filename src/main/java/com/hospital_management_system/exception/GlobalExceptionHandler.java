package com.hospital_management_system.exception;


import com.hospital_management_system.utils.ErrorDetails;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);


    //handle specific exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException exception, WebRequest webRequest) {
		log.debug(">>> Entering handleResourceNotFoundException(exception={},webRequest={})", exception, webRequest);
        ErrorDetails errorDetails = new ErrorDetails(new Date(), exception.getMessage(), webRequest.getDescription(false));
		log.debug("handleResourceNotFoundException(exception={},webRequest={}): errorDetails → {}", exception, webRequest, errorDetails);
		log.info("handleResourceNotFoundException(exception,webRequest)={},{}): SOC2-AUDIT [CC7.1]: System operation completed", exception, webRequest);
		log.debug("<<< Exiting handleResourceNotFoundException(exception={},webRequest={})", exception, webRequest);
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }


    //handle global (All) exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleAllException(Exception exception, WebRequest webRequest) {
		log.debug(">>> Entering handleAllException(exception={},webRequest={})", exception, webRequest);
        ErrorDetails errorDetails = new ErrorDetails(new Date(), exception.getMessage(), webRequest.getDescription(false));
		log.debug("handleAllException(exception={},webRequest={}): errorDetails → {}", exception, webRequest, errorDetails);
		log.debug("<<< Exiting handleAllException(exception={},webRequest={})", exception, webRequest);
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
