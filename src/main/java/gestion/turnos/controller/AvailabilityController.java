package gestion.turnos.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion.turnos.dto.AvailabilityDto;
import gestion.turnos.service.AvailabilityService;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

	@Autowired
	private AvailabilityService availabilityService;

	@GetMapping("/{id}")
	public AvailabilityDto getAvailability(@PathVariable UUID id) {
		return availabilityService.getAvailability(id);
	}

	@GetMapping("/professional/{professionalId}/organization/{organizationId}")
	public List<AvailabilityDto> getByProfessionalAndOrganization(
			@PathVariable UUID professionalId,
			@PathVariable UUID organizationId) {
		return availabilityService.getByProfessionalAndOrganization(professionalId, organizationId);
	}

	@GetMapping("/professional/{professionalId}/organization/{organizationId}/date/{date}")
	public List<AvailabilityDto> getByProfessionalOrganizationAndDate(
			@PathVariable UUID professionalId,
			@PathVariable UUID organizationId,
			@PathVariable LocalDate date) {
		return availabilityService.getByProfessionalOrganizationAndDate(professionalId, organizationId, date);
	}

	@GetMapping("/organization/{organizationId}/date/{date}")
	public List<AvailabilityDto> getByOrganizationAndDate(
			@PathVariable UUID organizationId,
			@PathVariable LocalDate date) {
		return availabilityService.getByOrganizationAndDate(organizationId, date);
	}

	@PostMapping
	public ResponseEntity<AvailabilityDto> createAvailability(@RequestBody AvailabilityDto dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(availabilityService.createAvailability(dto));
	}

	@PutMapping("/{id}")
	public AvailabilityDto modifyAvailability(@PathVariable UUID id, @RequestBody AvailabilityDto dto) {
		return availabilityService.modifyAvailability(id, dto);
	}

	@DeleteMapping("/{id}")
	public String deleteAvailability(@PathVariable UUID id) {
		return availabilityService.deleteAvailability(id);
	}
}
