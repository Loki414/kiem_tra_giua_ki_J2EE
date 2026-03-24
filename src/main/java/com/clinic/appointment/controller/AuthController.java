package com.clinic.appointment.controller;

import com.clinic.appointment.dto.RegisterForm;
import com.clinic.appointment.service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final RegistrationService registrationService;

    public AuthController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute RegisterForm registerForm,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        try {
            registrationService.registerPatient(
                    registerForm.getUsername(),
                    registerForm.getPassword(),
                    registerForm.getEmail()
            );
            redirectAttributes.addFlashAttribute("successMessage", "Dang ky thanh cong. Moi ban dang nhap.");
            return "redirect:/login";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("registerForm", registerForm);
            return "register";
        }
    }
}
