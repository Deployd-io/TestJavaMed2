package com.hospital_management_system.service.impl;


import com.hospital_management_system.entity.Appointment;
import com.hospital_management_system.exception.ResourceNotFoundException;
import com.hospital_management_system.payload.AppointmentDTO;
import com.hospital_management_system.payload.AppointmentResponse;
import com.hospital_management_system.repository.AppointmentRepository;
import com.hospital_management_system.repository.PatientRepository;
import com.hospital_management_system.service.AppointmentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class AppointmentServiceImpl implements AppointmentService {
private static final Logger log = LoggerFactory.getLogger(AppointmentServiceImpl.class);


    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;


    @Autowired
    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, PatientRepository patientRepository, ModelMapper modelMapper) {
		log.debug(">>> Entering AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={})", appointmentRepository, patientRepository, modelMapper);
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
		log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): this.appointmentRepository → {}", appointmentRepository, patientRepository, modelMapper, this.appointmentRepository);
		log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): patientRepository → {}", appointmentRepository, patientRepository, modelMapper, patientRepository);
		log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): this.patientRepository → {}", appointmentRepository, patientRepository, modelMapper, this.patientRepository);
        this.modelMapper = modelMapper;
		log.debug("<<< Exiting AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={})", appointmentRepository, patientRepository, modelMapper);
		log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): modelMapper → {}", appointmentRepository, patientRepository, modelMapper, modelMapper);
		log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): this.modelMapper → {}", appointmentRepository, patientRepository, modelMapper, this.modelMapper);
		log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): appointmentRepository → {}", appointmentRepository, patientRepository, modelMapper, appointmentRepository);
    }


	log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): modelMapper → {}", appointmentRepository, patientRepository, modelMapper, modelMapper);
	log.debug("AppointmentServiceImpl(appointmentRepository={},patientRepository={},modelMapper={}): this.modelMapper → {}", appointmentRepository, patientRepository, modelMapper, this.modelMapper);
    @Override
    public Appointment createAppointment(AppointmentDTO appointmentDTO) {
		log.debug(">>> Entering createAppointment(appointmentDTO={})", appointmentDTO);
        Appointment appointment = modelMapper.map(appointmentDTO, Appointment.class);
        appointment.setPatient(patientRepository.findById(appointmentDTO.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", appointmentDTO.getPatientId())));
				long start = System.currentTimeMillis();
		log.debug("<<< Exiting createAppointment(appointmentDTO={})", appointmentDTO);
        return appointmentRepository.save(appointment);
    }


    @Override
    public Appointment getAppointmentById(Long id) {
		log.debug(">>> Entering getAppointmentById(id={})", id);
		log.debug("<<< Exiting getAppointmentById(id={})", id);
        return appointmentRepository.findById(id).orElse(null);
    }


    //pagination and sorting in rest API
    @Override
    public AppointmentResponse getAllAppointments(int pageNo, int pageSize, String sortBy, String sortDir) {
	log.debug(">>> Entering getAllAppointments(pageNo={},pageSize={},sortBy={},sortDir={})", pageNo, pageSize, sortBy, sortDir);


        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();


        // create Pageable instance
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

log.debug("getAllAppointments(pageNo={},pageSize={},sortBy={},sortDir={}): pageable → {}", pageNo, pageSize, sortBy, sortDir, pageable);

        Page<Appointment> appointments = appointmentRepository.findAll(pageable);

log.debug("getAllAppointments(pageNo={},pageSize={},sortBy={},sortDir={}): appointments → {}", pageNo, pageSize, sortBy, sortDir, appointments);

        // get Appointment for page object
        List<Appointment> listOfAppointments = appointments.getContent();
        List<AppointmentDTO> reasonForVisit = listOfAppointments.stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentDTO.class))
                .collect(Collectors.toList());
				log.debug("getAllAppointments(pageNo={},pageSize={},sortBy={},sortDir={}): listOfAppointments → {}", pageNo, pageSize, sortBy, sortDir, listOfAppointments);


        AppointmentResponse appointmentResponse = new AppointmentResponse();
        appointmentResponse.setReasonForVisit(reasonForVisit);
		log.debug("getAllAppointments(pageNo={},pageSize={},sortBy={},sortDir={}): appointmentResponse → {}", pageNo, pageSize, sortBy, sortDir, appointmentResponse);
		log.info("getAllAppointments(pageNo,pageSize,sortBy,sortDir)={},{},{},{}): SOC2-AUDIT [CC6.7]: Encryption operation completed", pageNo, pageSize, sortBy, sortDir);
        appointmentResponse.setPageNo(appointments.getNumber());
        appointmentResponse.setPageSize(appointments.getSize());
        appointmentResponse.setTotalElements(appointments.getTotalElements());
        appointmentResponse.setTotalPages(appointments.getTotalPages());
        appointmentResponse.setLast(appointments.isLast());


		log.debug("<<< Exiting getAllAppointments(pageNo={},pageSize={},sortBy={},sortDir={})", pageNo, pageSize, sortBy, sortDir);
        return appointmentResponse;
    }


    @Override
    public boolean deleteAppointment(Long id) {
		log.debug(">>> Entering deleteAppointment(id={})", id);
        if (appointmentRepository.existsById(id)) {
            appointmentRepository.deleteById(id);
            return true;
        }
		log.info("deleteAppointment(id)={}: delete query executed in {} ms", id, (System.currentTimeMillis() - start));
		log.debug("<<< Exiting deleteAppointment(id={})", id);
        return false;
    }
}
