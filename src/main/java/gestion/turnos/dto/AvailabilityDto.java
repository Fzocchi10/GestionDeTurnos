package gestion.turnos.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public class AvailabilityDto {
	private UUID id;
	private UUID professionalId;
	private UUID organizationId;
	private LocalDate date;
	private LocalTime startTime;
	private LocalTime endTime;
	private Integer slotDurationMinutes;

	public AvailabilityDto() {}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public UUID getProfessionalId() {
		return professionalId;
	}

	public void setProfessionalId(UUID professionalId) {
		this.professionalId = professionalId;
	}

	public UUID getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(UUID organizationId) {
		this.organizationId = organizationId;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public Integer getSlotDurationMinutes() {
		return slotDurationMinutes;
	}

	public void setSlotDurationMinutes(Integer slotDurationMinutes) {
		this.slotDurationMinutes = slotDurationMinutes;
	}
}
