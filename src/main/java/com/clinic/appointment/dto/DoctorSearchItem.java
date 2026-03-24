package com.clinic.appointment.dto;

public class DoctorSearchItem {
    private Long id;
    private String name;
    private String image;
    private String specialty;
    private String department;

    public DoctorSearchItem(Long id, String name, String image, String specialty, String department) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.specialty = specialty;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public String getSpecialty() {
        return specialty;
    }

    public String getDepartment() {
        return department;
    }
}
