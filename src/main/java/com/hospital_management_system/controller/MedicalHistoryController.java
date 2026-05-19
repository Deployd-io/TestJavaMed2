package com.hospital_management_system.controller;


import com.hospital_management_system.entity.MedicalHistory;
import com.hospital_management_system.service.MedicalHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;




@RestController
@RequestMapping("/api/medical-history")
public class MedicalHistoryController {
private static final Logger log = LoggerFactory.getLogger(MedicalHistoryController.class);


    private final MedicalHistoryService medicalHistoryService;


    @Autowired
    public MedicalHistoryController(MedicalHistoryService medicalHistoryService) {
		log.debug(">>> Entering MedicalHistoryController(medicalHistoryService={})", medicalHistoryService);
        this.medicalHistoryService = medicalHistoryService;
		log.debug("<<< Exiting MedicalHistoryController(medicalHistoryService={})", medicalHistoryService);
		log.debug("MedicalHistoryController(medicalHistoryService={}): this.medicalHistoryService → {}", medicalHistoryService, this.medicalHistoryService);
		log.debug("MedicalHistoryController(medicalHistoryService={}): medicalHistoryService → {}", medicalHistoryService, medicalHistoryService);
    }

log.debug("MedicalHistoryController(medicalHistoryService={}): this.medicalHistoryService → {}", medicalHistoryService, this.medicalHistoryService);
log.debug("MedicalHistoryController(medicalHistoryService={}): medicalHistoryService → {}", medicalHistoryService, medicalHistoryService);

    @GetMapping("/{id}")
    public ResponseEntity<MedicalHistory> getMedicalHistoryById(@PathVariable("id") Long id) {
        MedicalHistory medicalHistory = medicalHistoryService.getMedicalHistoryById(id);
        if (medicalHistory == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(medicalHistory);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicalHistoryById(@PathVariable("id") Long id) {
        boolean deleted = medicalHistoryService.deleteMedicalHistoryById(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
