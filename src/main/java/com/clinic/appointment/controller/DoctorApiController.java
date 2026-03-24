package com.clinic.appointment.controller;

import com.clinic.appointment.dto.DoctorSearchItem;
import com.clinic.appointment.entity.Doctor;
import com.clinic.appointment.service.DoctorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DoctorApiController {

    private final DoctorService doctorService;

    public DoctorApiController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/api/doctors/search")
    public List<DoctorSearchItem> search(@RequestParam(defaultValue = "") String keyword) {
        List<Doctor> doctors = doctorService.searchDoctorsForAjax(keyword);
        return doctors.stream()
                .map(doctor -> new DoctorSearchItem(
                        doctor.getId(),
                        doctor.getName(),
                        doctor.getImage(),
                        doctor.getSpecialty(),
                        doctor.getDepartment() != null ? doctor.getDepartment().getName() : ""
                ))
                .toList();
    }
}
