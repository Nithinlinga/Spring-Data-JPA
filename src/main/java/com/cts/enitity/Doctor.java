package com.cts.enitity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("doctor")
public class Doctor extends Users {

	private String medicalArea;

	public String getMedicalArea() {
		return medicalArea;
	}

	public void setMedicalArea(String medicalArea) {
		this.medicalArea = medicalArea;
	}
	
}
