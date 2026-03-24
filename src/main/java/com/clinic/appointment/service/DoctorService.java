package com.clinic.appointment.service;

import com.clinic.appointment.entity.Doctor;
import com.clinic.appointment.entity.Department;
import com.clinic.appointment.repository.DepartmentRepository;
import com.clinic.appointment.repository.DoctorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorService(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    public Page<Doctor> getDoctors(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return doctorRepository.findAll(pageable);
    }

    public Page<Doctor> searchDoctors(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        if (keyword == null || keyword.isBlank()) {
            return doctorRepository.findAll(pageable);
        }
        return doctorRepository.findByNameContainingIgnoreCase(keyword.trim(), pageable);
    }

    public List<Doctor> searchDoctorsForAjax(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return doctorRepository.findAll();
        }
        return doctorRepository.findTop20ByNameContainingIgnoreCaseOrderByNameAsc(keyword.trim());
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll(Sort.by("id").ascending());
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + id));
    }

    public Doctor createDoctor(String name, String image, String specialty, Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + departmentId));

        Doctor doctor = new Doctor();
        doctor.setName(name);
        doctor.setImage(image);
        doctor.setSpecialty(specialty);
        doctor.setDepartment(department);
        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Long id, String name, String image, String specialty, Long departmentId) {
        Doctor doctor = getDoctorById(id);
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + departmentId));

        doctor.setName(name);
        doctor.setImage(image);
        doctor.setSpecialty(specialty);
        doctor.setDepartment(department);
        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new IllegalArgumentException("Doctor not found with id: " + id);
        }
        doctorRepository.deleteById(id);
    }
}
