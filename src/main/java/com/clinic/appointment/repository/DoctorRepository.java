package com.clinic.appointment.repository;

import com.clinic.appointment.entity.Doctor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Override
    @EntityGraph(attributePaths = "department")
    org.springframework.data.domain.Page<Doctor> findAll(org.springframework.data.domain.Pageable pageable);

    @Override
    @EntityGraph(attributePaths = "department")
    List<Doctor> findAll();

    @Override
    @EntityGraph(attributePaths = "department")
    Optional<Doctor> findById(Long id);

    @EntityGraph(attributePaths = "department")
    org.springframework.data.domain.Page<Doctor> findByNameContainingIgnoreCase(
            String keyword,
            org.springframework.data.domain.Pageable pageable
    );

    @EntityGraph(attributePaths = "department")
    List<Doctor> findTop20ByNameContainingIgnoreCaseOrderByNameAsc(String keyword);
}
