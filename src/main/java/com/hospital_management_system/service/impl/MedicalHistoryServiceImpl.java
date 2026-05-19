package com.hospital_management_system.service.impl;

import com.hospital_management_system.entity.MedicalHistory;
import com.hospital_management_system.repository.MedicalHistoryRepository;
import com.hospital_management_system.service.MedicalHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class MedicalHistoryServiceImpl implements MedicalHistoryService {
private static final Logger log = LoggerFactory.getLogger(MedicalHistoryServiceImpl.class);


    private final MedicalHistoryRepository medicalHistoryRepository;


    @Autowired
    public MedicalHistoryServiceImpl(MedicalHistoryRepository medicalHistoryRepository) {
		log.debug(">>> Entering MedicalHistoryServiceImpl(medicalHistoryRepository={})", medicalHistoryRepository);
        this.medicalHistoryRepository = medicalHistoryRepository;
		log.debug("<<< Exiting MedicalHistoryServiceImpl(medicalHistoryRepository={})", medicalHistoryRepository);
		log.debug("MedicalHistoryServiceImpl(medicalHistoryRepository={}): this.medicalHistoryRepository → {}", medicalHistoryRepository, this.medicalHistoryRepository);
		log.debug("MedicalHistoryServiceImpl(medicalHistoryRepository={}): medicalHistoryRepository → {}", medicalHistoryRepository, medicalHistoryRepository);
    }

log.debug("MedicalHistoryServiceImpl(medicalHistoryRepository={}): this.medicalHistoryRepository → {}", medicalHistoryRepository, this.medicalHistoryRepository);
log.debug("MedicalHistoryServiceImpl(medicalHistoryRepository={}): medicalHistoryRepository → {}", medicalHistoryRepository, medicalHistoryRepository);

    @Override
    public MedicalHistory getMedicalHistoryById(Long id) {
	log.debug(">>> Entering getMedicalHistoryById(id={})", id);
	long start = System.currentTimeMillis();


		log.info("getMedicalHistoryById(id)={}: find query executed in {} ms", id, (System.currentTimeMillis() - start));
		log.debug("<<< Exiting getMedicalHistoryById(id={})", id);
        return medicalHistoryRepository.findById(id).orElse(null);
    }


    @Override
    public boolean deleteMedicalHistoryById(Long id) {
		log.debug(">>> Entering deleteMedicalHistoryById(id={})", id);
        if (medicalHistoryRepository.existsById(id)) {
            medicalHistoryRepository.deleteById(id);
            return true;
        }
		log.info("deleteMedicalHistoryById(id)={}: delete query executed in {} ms", id, (System.currentTimeMillis() - start));
		log.debug("<<< Exiting deleteMedicalHistoryById(id={})", id);
        return false;
    }
}


