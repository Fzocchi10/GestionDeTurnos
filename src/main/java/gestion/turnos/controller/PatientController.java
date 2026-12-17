package gestion.turnos.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import gestion.turnos.dto.PatientDto;
import gestion.turnos.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {

	@Autowired
	private PatientService patientService;

	@GetMapping("/{id}")
	public PatientDto getPatient(@PathVariable UUID id) {
		return patientService.getPatient(id);
	}

	@GetMapping("/organization/{organizationId}")
	public List<PatientDto> getPatientsByOrganization(@PathVariable UUID organizationId) {
		return patientService.getPatientsByOrganization(organizationId);
	}

	@GetMapping("/organization/{organizationId}/search")
	public List<PatientDto> getPatientsByLastname(
			@PathVariable UUID organizationId,
			@RequestParam String lastname) {
		return patientService.getPatientsByLastname(lastname, organizationId);
	}

	@GetMapping("/organization/{organizationId}/national-id/{nationalId}")
	public PatientDto getPatientByNationalId(
			@PathVariable UUID organizationId,
			@PathVariable String nationalId) {
		return patientService.getPatientByNationalId(nationalId, organizationId);
	}

	@PostMapping
	public ResponseEntity<PatientDto> createPatient(@RequestBody PatientDto dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(patientService.createPatient(dto));
	}

	@PutMapping("/{id}")
	public PatientDto modifyPatient(@PathVariable UUID id, @RequestBody PatientDto dto) {
		return patientService.modifyPatient(id, dto);
	}

	@DeleteMapping("/{id}")
	public String deletePatient(@PathVariable UUID id) {
		return patientService.deletePatient(id);
	}
}
