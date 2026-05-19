package com.hospital_management_system.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Data
@AllArgsConstructor
@NoArgsConstructor


public class AppointmentResponse {                                      //        ……………………..(pagination)


    private List<AppointmentDTO> reasonForVisit;
	log.debug(">>> Entering getReasonForVisit()");
    private int pageNo;
	log.debug(">>> Entering getPageNo()");
    private int pageSize;
	log.debug(">>> Entering getPageSize()");
    private long totalElements;
	log.debug(">>> Entering getTotalElements()");
    private int totalPages;
	log.debug(">>> Entering getTotalPages()");
    private boolean last;
	log.debug(">>> Entering getLast()");

log.debug(">>> Entering setReasonForVisit(reasonForVisit={})", reasonForVisit);

	log.debug(">>> Entering setPageNo(pageNo={})", pageNo);
    public static AppointmentResponse build(List<AppointmentDTO> reasonForVisit, int pageNo, int pageSize, long totalElements, int totalPages, boolean last) {
		private static final Logger log = LoggerFactory.getLogger(AppointmentResponse.class);
		log.debug(">>> Entering build(reasonForVisit={},pageNo={},pageSize={},totalElements={},totalPages={},last={})", reasonForVisit, pageNo, pageSize, totalElements, totalPages, last);
		log.debug("<<< Exiting build(reasonForVisit={},pageNo={},pageSize={},totalElements={},totalPages={},last={})", reasonForVisit, pageNo, pageSize, totalElements, totalPages, last);
        return new AppointmentResponse(reasonForVisit, pageNo, pageSize, totalElements, totalPages, last);
    }
}
