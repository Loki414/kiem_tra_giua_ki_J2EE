package com.clinic.appointment.controller;

import com.clinic.appointment.entity.Doctor;
import com.clinic.appointment.service.DoctorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private static final int PAGE_SIZE = 5;
    private final DoctorService doctorService;
    private final boolean googleOAuthEnabled;

    public HomeController(DoctorService doctorService,
                          @Value("${app.oauth2.google.enabled:false}") boolean googleOAuthEnabled) {
        this.doctorService = doctorService;
        this.googleOAuthEnabled = googleOAuthEnabled;
    }

    @GetMapping("/home")
    public String home(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "") String keyword,
                       Model model,
                       Authentication authentication) {
        Page<Doctor> doctorPage = doctorService.searchDoctors(keyword, page, PAGE_SIZE);
        boolean isAdmin = authentication != null
                && authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority -> "ROLE_ADMIN".equals(grantedAuthority.getAuthority()));
        boolean isPatient = authentication != null
                && authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch("ROLE_PATIENT"::equals);
        model.addAttribute("doctorPage", doctorPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("keyword", keyword);
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("isPatient", isPatient);
        model.addAttribute("googleOAuthEnabled", googleOAuthEnabled);
        return "home";
    }
}
