package gestion.turnos.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="patient")
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	
	@Column(length=50,nullable= false)
	private String name;
	
	@Column(length=50,nullable= false)
	private String lastname;
	
	@Column(length=20,nullable= false)
	private String national_id;
	
	@Column(nullable= false)
	private LocalDate birth_date;
	
	@Column(length=100,nullable= false)
	private String address;
	
	@Column(length=100,nullable= false)
	private String city;
	
	@Column(length=80,nullable= false)
	private String health_insurance;
	
	@Column(length=80,nullable= false)
	private String insurance_member_number;
	
	@Column(nullable= false)
	private LocalDate registration_date;
	
	@Column(nullable= false)
	private Boolean status;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;
	
	@PrePersist
	public void prePersist() {
		registration_date = LocalDate.now();
	}
	
	public Patient() {};
	
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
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

	public String getNational_id() {
		return national_id;
	}

	public void setNational_id(String national_id) {
		this.national_id = national_id;
	}

	public LocalDate getBirth_date() {
		return birth_date;
	}

	public void setBirth_date(LocalDate birth_date) {
		this.birth_date = birth_date;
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

	public String getHealth_insurance() {
		return health_insurance;
	}

	public void setHealth_insurance(String health_insurance) {
		this.health_insurance = health_insurance;
	}

	public String getInsurance_member_number() {
		return insurance_member_number;
	}

	public void setInsurance_member_number(String insurance_member_number) {
		this.insurance_member_number = insurance_member_number;
	}

	public LocalDate getRegistration_date() {
		return registration_date;
	}

	public void setRegistration_date(LocalDate registration_date) {
		this.registration_date = registration_date;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	

}
