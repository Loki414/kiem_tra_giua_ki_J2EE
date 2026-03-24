package com.clinic.appointment.repository;

import com.clinic.appointment.entity.Appointment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @EntityGraph(attributePaths = {"doctor", "doctor.department"})
    List<Appointment> findByPatientUsernameOrderByAppointmentDateDesc(String username);
}
