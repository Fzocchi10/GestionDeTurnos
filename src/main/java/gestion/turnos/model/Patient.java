package gestion.turnos.model;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="patient")
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(length=50,nullable= false)
	private String name;
	
	@Column(length=50,nullable= false)
	private String lastname;
	
	@Column(length=20,nullable= false, name = "national_id")
	private String nationalId;
	
	@Column(nullable= false, name ="birth_date")
	private LocalDate birthDate;
	
	@Column(length=100,nullable= false)
	private String address;
	
	@Column(length=100,nullable= false)
	private String city;
	
	@Column(length=80,nullable= false, name = "health_insurance")
	private String healthInsurance;
	
	@Column(length=80,nullable= false, name = "insurance_member_number")
	private String insuranceMemberNumber;
	
	@Column(nullable= false, name = "registration_date")
	private LocalDate registrationDate;
	
	@Column(nullable= false)
	private Boolean status;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;
	
	@PrePersist
	public void prePersist() {
		registrationDate = LocalDate.now();
	}
	
	public Patient() {};
	
	
	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getNationalId() {
		return nationalId;
	}

	public void setNationalId(String national_id) {
		this.nationalId = national_id;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birth_date) {
		this.birthDate = birth_date;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getHealthInsurance() {
		return healthInsurance;
	}

	public void setHealthInsurance(String health_insurance) {
		this.healthInsurance = health_insurance;
	}

	public String getInsuranceMemberNumber() {
		return insuranceMemberNumber;
	}

	public void setInsuranceMemberNumber(String insurance_member_number) {
		this.insuranceMemberNumber = insurance_member_number;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(LocalDate registration_date) {
		this.registrationDate = registration_date;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public Organization getOrganization() {
		return organization;
	}

	public void setOrganization(Organization organization) {
		this.organization = organization;
	}


}
