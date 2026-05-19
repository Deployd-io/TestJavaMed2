package com.hospital_management_system.controller;

import com.hospital_management_system.entity.Appointment;
import com.hospital_management_system.payload.AppointmentResponse;
import com.hospital_management_system.service.AppointmentService;
import com.hospital_management_system.utils.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
private static final Logger log = LoggerFactory.getLogger(AppointmentController.class);


    private final AppointmentService appointmentService;


    @Autowired
    public AppointmentController(AppointmentService appointmentService) {
		log.debug(">>> Entering AppointmentController(appointmentService={})", appointmentService);
        this.appointmentService = appointmentService;
		log.debug("<<< Exiting AppointmentController(appointmentService={})", appointmentService);
		log.debug("AppointmentController(appointmentService={}): this.appointmentService → {}", appointmentService, this.appointmentService);
		log.debug("AppointmentController(appointmentService={}): appointmentService → {}", appointmentService, appointmentService);
    }

log.debug("AppointmentController(appointmentService={}): this.appointmentService → {}", appointmentService, this.appointmentService);
log.debug("AppointmentController(appointmentService={}): appointmentService → {}", appointmentService, appointmentService);



    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
		log.debug(">>> Entering getAppointmentById(id={})", id);
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment == null) {
			log.debug("getAppointmentById(id={}): appointment → {}", id, appointment);
            return ResponseEntity.notFound().build();
        }
		log.debug("<<< Exiting getAppointmentById(id={})", id);
        return ResponseEntity.ok(appointment);
    }


    @GetMapping
    public AppointmentResponse getAllAppointments(
            @RequestParam(value = "pageNo", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER, required = false)  int pageNo,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.DEFAULT_PAGE_SIZE, required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.DEFAULT_PAGE_SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.DEFAULT_SORT_DIR, required = false) String sortDir
    ){
        return appointmentService.getAllAppointments(pageNo, pageSize, sortBy, sortDir);
    }




    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
		log.debug(">>> Entering deleteAppointment(id={})", id);
        boolean deleted = appointmentService.deleteAppointment(id);
        if (deleted) {
			log.debug("deleteAppointment(id={}): deleted → {}", id, deleted);
            return ResponseEntity.noContent().build();
        }
		log.debug("<<< Exiting deleteAppointment(id={})", id);
        return ResponseEntity.notFound().build();  }  }
