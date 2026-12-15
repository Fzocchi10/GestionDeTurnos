package gestion.turnos.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="professional")
public class Professional {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(length=80,nullable= false)
	private String name;
	
	@Column(length=80,nullable= false)
	private String lastname;
	
	@Column(length=80,nullable= false, name = "license_number")
	private String licenseNumber;
	
	@Column(length=80,nullable= false)
	private String phone;
	
	@Column(length=100,nullable= false)
	private String email;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="user_id",nullable= false)
	private User user;
	
	@Column(nullable= false)
	private Boolean status;
	
	@OneToMany(mappedBy = "professional")
	private Set<ProfessionalSpecialty> specialties = new HashSet<>();
	
	@OneToMany(mappedBy = "professional")
	private List<OrganizationProfessional> organizations = new ArrayList<>();
	
	public Professional() {}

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

	public String getLicenseNumber() {
		return licenseNumber;
	}

	public void setLicenseNumber(String license_number) {
		this.licenseNumber = license_number;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	};
	
}
