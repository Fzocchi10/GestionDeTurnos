package gestion.turnos.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="availability")
public class Availability {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	
	@Column
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professional_id", nullable = false)
	private Professional professional;
	
	@Column(nullable= false)
	private LocalDate date;
	
	@Column
	private LocalTime start_time;
	
	@Column
	private LocalTime end_time;
	
	@Column
	private Integer  duracion_turno;
	
	public Availability() {};

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Professional getProfessional() {
		return professional;
	}

	public void setProfessional(Professional professional) {
		this.professional = professional;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getStart_time() {
		return start_time;
	}

	public void setStart_time(LocalTime start_time) {
		this.start_time = start_time;
	}

	public LocalTime getEnd_time() {
		return end_time;
	}

	public void setEnd_time(LocalTime end_time) {
		this.end_time = end_time;
	}

	public Integer getDuracion_turno() {
		return duracion_turno;
	}

	public void setDuracion_turno(Integer duracion_turno) {
		this.duracion_turno = duracion_turno;
	};
	
}
