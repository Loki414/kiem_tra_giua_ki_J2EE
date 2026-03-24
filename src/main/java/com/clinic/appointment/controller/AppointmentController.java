package com.clinic.appointment.controller;

import com.clinic.appointment.dto.AppointmentForm;
import com.clinic.appointment.entity.Doctor;
import com.clinic.appointment.service.AppointmentService;
import com.clinic.appointment.service.DoctorService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final DoctorService doctorService;

    public AppointmentController(AppointmentService appointmentService, DoctorService doctorService) {
        this.appointmentService = appointmentService;
        this.doctorService = doctorService;
    }

    @GetMapping("/enroll/{doctorId}")
    public String showAppointmentForm(@PathVariable Long doctorId, Model model) {
        Doctor doctor = doctorService.getDoctorById(doctorId);
        model.addAttribute("doctor", doctor);
        model.addAttribute("appointmentForm", new AppointmentForm());
        return "appointment-form";
    }

    @PostMapping("/enroll/{doctorId}")
    public String createAppointment(@PathVariable Long doctorId,
                                    @ModelAttribute AppointmentForm appointmentForm,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) {
        appointmentService.createAppointment(
                authentication.getName(),
                doctorId,
                appointmentForm.getAppointmentDate()
        );
        redirectAttributes.addFlashAttribute("successMessage", "Dat lich thanh cong.");
        return "redirect:/my-appointments";
    }

    @GetMapping("/my-appointments")
    public String myAppointments(Authentication authentication, Model model) {
        model.addAttribute("appointments", appointmentService.getAppointmentsByPatient(authentication.getName()));
        return "my-appointments";
    }
}
