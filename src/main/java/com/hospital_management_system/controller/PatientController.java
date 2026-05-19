package com.hospital_management_system.controller;


import com.hospital_management_system.entity.Patient;
import com.hospital_management_system.payload.PatientDTO;
import com.hospital_management_system.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/api/patients")
public class PatientController {
private static final Logger log = LoggerFactory.getLogger(PatientController.class);


    private final PatientService patientService;


    @Autowired
    public PatientController(PatientService patientService) {
	log.debug(">>> Entering PatientController(patientService={})", patientService);


		log.debug("PatientController(patientService={}): patientService → {}", patientService, patientService);
        this.patientService = patientService;
		log.debug("<<< Exiting PatientController(patientService={})", patientService);
		log.debug("PatientController(patientService={}): this.patientService → {}", patientService, this.patientService);
    }

log.debug("PatientController(patientService={}): this.patientService → {}", patientService, this.patientService);

    @PreAuthorize("hasRole('ADMIN')") // Only admin can create
    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody PatientDTO patientDTO) {
		log.debug(">>> Entering createPatient(patientDTO={})", patientDTO);
        Patient patient = patientService.createPatient(patientDTO);
		log.debug("createPatient(patientDTO={}): patient → {}", patientDTO, patient);
		log.info("createPatient(patientDTO)={}): SOC2-AUDIT [CC7.1]: System operation completed", patientDTO);
		log.debug("<<< Exiting createPatient(patientDTO={})", patientDTO);
        return new ResponseEntity<>(patient, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
		log.debug(">>> Entering getAllPatients()");
        List<Patient> patients = patientService.getAllPatients();
		log.debug("getAllPatients(): patients → {}", patients);
		log.info("getAllPatients()=null): SOC2-AUDIT [CC7.1]: System operation completed");
		log.debug("<<< Exiting getAllPatients()");
        return new ResponseEntity<>(patients, HttpStatus.OK);
    }


}

