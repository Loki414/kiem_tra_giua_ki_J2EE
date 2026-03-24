package com.clinic.appointment.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {

    private final JdbcTemplate jdbcTemplate;

    public RegistrationService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public void registerPatient(String username, String password, String email) {
        Integer existedUsername = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM patient WHERE username = ?",
                Integer.class,
                username
        );
        if (existedUsername != null && existedUsername > 0) {
            throw new IllegalArgumentException("Username already exists.");
        }

        Integer existedEmail = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM patient WHERE email = ?",
                Integer.class,
                email
        );
        if (existedEmail != null && existedEmail > 0) {
            throw new IllegalArgumentException("Email already exists.");
        }

        jdbcTemplate.update(
                "INSERT INTO patient (username, password, email) VALUES (?, ?, ?)",
                username, password, email
        );

        Long patientId = jdbcTemplate.queryForObject(
                "SELECT id FROM patient WHERE username = ?",
                Long.class,
                username
        );
        Long roleId = jdbcTemplate.queryForObject(
                "SELECT role_id FROM role WHERE name = 'PATIENT'",
                Long.class
        );
        if (patientId == null || roleId == null) {
            throw new IllegalStateException("Cannot assign PATIENT role.");
        }

        jdbcTemplate.update(
                "INSERT INTO patient_role (patient_id, role_id) VALUES (?, ?)",
                patientId, roleId
        );
    }
}
