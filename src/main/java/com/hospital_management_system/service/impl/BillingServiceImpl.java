package com.hospital_management_system.service.impl;

import com.hospital_management_system.entity.Billing;
import com.hospital_management_system.repository.BillingRepository;
import com.hospital_management_system.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class BillingServiceImpl implements BillingService {
private static final Logger log = LoggerFactory.getLogger(BillingServiceImpl.class);


    private final BillingRepository billingRepository;


    @Autowired
    public BillingServiceImpl(BillingRepository billingRepository) {
	log.debug(">>> Entering BillingServiceImpl(billingRepository={})", billingRepository);


		log.debug("BillingServiceImpl(billingRepository={}): billingRepository → {}", billingRepository, billingRepository);
        this.billingRepository = billingRepository;
		log.debug("<<< Exiting BillingServiceImpl(billingRepository={})", billingRepository);
		log.debug("BillingServiceImpl(billingRepository={}): this.billingRepository → {}", billingRepository, this.billingRepository);
    }

log.debug("BillingServiceImpl(billingRepository={}): this.billingRepository → {}", billingRepository, this.billingRepository);

    @Override
    public Billing getBillingById(Long id) {
	log.debug(">>> Entering getBillingById(id={})", id);
	long start = System.currentTimeMillis();


		log.info("getBillingById(id)={}: find query executed in {} ms", id, (System.currentTimeMillis() - start));
		log.debug("<<< Exiting getBillingById(id={})", id);
        return billingRepository.findById(id).orElse(null);
    }


    @Override
    public boolean deleteBillingById(Long id) {
		log.debug(">>> Entering deleteBillingById(id={})", id);
        if (billingRepository.existsById(id)) {
            billingRepository.deleteById(id);
            return true;
        }
		log.info("deleteBillingById(id)={}: delete query executed in {} ms", id, (System.currentTimeMillis() - start));
		log.debug("<<< Exiting deleteBillingById(id={})", id);
        return false;
    }
}
