package com.smartbooking.domain.entities;

import jakarta.persistence.Entity;

@Entity

public class Provider extends User {

    private String speciality;

    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }
}
