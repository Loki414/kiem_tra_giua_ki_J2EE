package com.clinic.appointment.controller;

import com.clinic.appointment.dto.DoctorForm;
import com.clinic.appointment.entity.Doctor;
import com.clinic.appointment.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/doctors")
public class AdminDoctorController {

    private final DoctorService doctorService;

    public AdminDoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "admin-doctor-list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("formTitle", "Create Doctor");
        model.addAttribute("submitLabel", "Create");
        model.addAttribute("doctorForm", new DoctorForm());
        model.addAttribute("departments", doctorService.getAllDepartments());
        return "admin-doctor-form";
    }

    @PostMapping("/create")
    public String createDoctor(@ModelAttribute DoctorForm doctorForm, RedirectAttributes redirectAttributes) {
        doctorService.createDoctor(
                doctorForm.getName(),
                doctorForm.getImage(),
                doctorForm.getSpecialty(),
                doctorForm.getDepartmentId()
        );
        redirectAttributes.addFlashAttribute("successMessage", "Create doctor successfully.");
        return "redirect:/admin/doctors";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        DoctorForm doctorForm = new DoctorForm();
        doctorForm.setName(doctor.getName());
        doctorForm.setImage(doctor.getImage());
        doctorForm.setSpecialty(doctor.getSpecialty());
        doctorForm.setDepartmentId(doctor.getDepartment().getId());

        model.addAttribute("doctorId", id);
        model.addAttribute("formTitle", "Update Doctor");
        model.addAttribute("submitLabel", "Update");
        model.addAttribute("doctorForm", doctorForm);
        model.addAttribute("departments", doctorService.getAllDepartments());
        return "admin-doctor-form";
    }

    @PostMapping("/{id}/edit")
    public String updateDoctor(@PathVariable Long id,
                               @ModelAttribute DoctorForm doctorForm,
                               RedirectAttributes redirectAttributes) {
        doctorService.updateDoctor(
                id,
                doctorForm.getName(),
                doctorForm.getImage(),
                doctorForm.getSpecialty(),
                doctorForm.getDepartmentId()
        );
        redirectAttributes.addFlashAttribute("successMessage", "Update doctor successfully.");
        return "redirect:/admin/doctors";
    }

    @PostMapping("/{id}/delete")
    public String deleteDoctor(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        doctorService.deleteDoctor(id);
        redirectAttributes.addFlashAttribute("successMessage", "Delete doctor successfully.");
        return "redirect:/admin/doctors";
    }
}
