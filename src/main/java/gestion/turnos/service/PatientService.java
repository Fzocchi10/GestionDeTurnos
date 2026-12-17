package gestion.turnos.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import gestion.turnos.dto.PatientDto;
import gestion.turnos.model.Organization;
import gestion.turnos.model.Patient;
import gestion.turnos.repository.OrganizationRepository;
import gestion.turnos.repository.PatientRepository;

@Service
public class PatientService {

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private OrganizationRepository organizationRepository;

	@Transactional(readOnly = true)
	public PatientDto getPatient(UUID id) {
		Patient patient = patientRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
		return toDto(patient);
	}

	@Transactional(readOnly = true)
	public List<PatientDto> getPatientsByOrganization(UUID organizationId) {
		return patientRepository.findByOrganization_Id(organizationId).stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional(readOnly = true)
	public List<PatientDto> getPatientsByLastname(String lastname, UUID organizationId) {
		return patientRepository.findByOrganization_IdAndLastnameContainingIgnoreCase(organizationId, lastname).stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional(readOnly = true)
	public PatientDto getPatientByNationalId(String nationalId, UUID organizationId) {
		Patient patient = patientRepository.findByNationalIdAndOrganization_Id(nationalId, organizationId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
		return toDto(patient);
	}

	@Transactional
	public PatientDto createPatient(PatientDto dto) {
		Organization organization = organizationRepository.findById(dto.getOrganizationId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organization not found"));

		if (patientRepository.findByNationalIdAndOrganization_Id(dto.getNationalId(), dto.getOrganizationId()).isPresent()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Patient already registered in this organization");
		}

		Patient patient = new Patient();
		applyDtoFields(patient, dto, organization);
		patient.setStatus(dto.getStatus() != null ? dto.getStatus() : true);

		return toDto(patientRepository.save(patient));
	}

	@Transactional
	public PatientDto modifyPatient(UUID id, PatientDto dto) {
		Patient patient = patientRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

		Organization organization = patient.getOrganization();
		if (dto.getOrganizationId() != null && !dto.getOrganizationId().equals(organization.getId())) {
			organization = organizationRepository.findById(dto.getOrganizationId())
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organization not found"));
		}

		applyDtoFields(patient, dto, organization);
		if (dto.getStatus() != null) {
			patient.setStatus(dto.getStatus());
		}

		return toDto(patientRepository.save(patient));
	}

	@Transactional
	public String deletePatient(UUID id) {
		if (!patientRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found");
		}
		patientRepository.deleteById(id);
		return "Patient successfully deleted";
	}

	private void applyDtoFields(Patient patient, PatientDto dto, Organization organization) {
		patient.setName(dto.getName());
		patient.setLastname(dto.getLastname());
		patient.setNationalId(dto.getNationalId());
		patient.setBirthDate(dto.getBirthDate());
		patient.setAddress(dto.getAddress());
		patient.setCity(dto.getCity());
		patient.setHealthInsurance(dto.getHealthInsurance());
		patient.setInsuranceMemberNumber(dto.getInsuranceMemberNumber());
		patient.setOrganization(organization);
	}

	private PatientDto toDto(Patient patient) {
		PatientDto dto = new PatientDto();
		dto.setId(patient.getId());
		dto.setName(patient.getName());
		dto.setLastname(patient.getLastname());
		dto.setNationalId(patient.getNationalId());
		dto.setBirthDate(patient.getBirthDate());
		dto.setAddress(patient.getAddress());
		dto.setCity(patient.getCity());
		dto.setHealthInsurance(patient.getHealthInsurance());
		dto.setInsuranceMemberNumber(patient.getInsuranceMemberNumber());
		dto.setRegistrationDate(patient.getRegistrationDate());
		dto.setStatus(patient.getStatus());
		dto.setOrganizationId(patient.getOrganization().getId());
		return dto;
	}
}
