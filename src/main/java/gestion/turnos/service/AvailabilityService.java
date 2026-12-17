package gestion.turnos.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import gestion.turnos.dto.AvailabilityDto;
import gestion.turnos.model.Availability;
import gestion.turnos.model.Organization;
import gestion.turnos.model.Professional;
import gestion.turnos.repository.AvailabilityRepository;
import gestion.turnos.repository.OrganizationRepository;
import gestion.turnos.repository.ProfessionalRepository;

@Service
public class AvailabilityService {

	@Autowired
	private AvailabilityRepository availabilityRepository;

	@Autowired
	private ProfessionalRepository professionalRepository;

	@Autowired
	private OrganizationRepository organizationRepository;

	@Transactional(readOnly = true)
	public AvailabilityDto getAvailability(UUID id) {
		Availability availability = availabilityRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Availability not found"));
		return toDto(availability);
	}

	@Transactional(readOnly = true)
	public List<AvailabilityDto> getByProfessionalAndOrganization(UUID professionalId, UUID organizationId) {
		return availabilityRepository.findByProfessional_IdAndOrganization_Id(professionalId, organizationId).stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional(readOnly = true)
	public List<AvailabilityDto> getByProfessionalOrganizationAndDate(UUID professionalId, UUID organizationId, LocalDate date) {
		return availabilityRepository.findByProfessional_IdAndOrganization_IdAndDate(professionalId, organizationId, date).stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional(readOnly = true)
	public List<AvailabilityDto> getByOrganizationAndDate(UUID organizationId, LocalDate date) {
		return availabilityRepository.findByOrganization_IdAndDate(organizationId, date).stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional
	public AvailabilityDto createAvailability(AvailabilityDto dto) {
		validateSchedule(dto);

		Professional professional = professionalRepository.findById(dto.getProfessionalId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Professional not found"));
		Organization organization = organizationRepository.findById(dto.getOrganizationId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organization not found"));

		Availability availability = new Availability();
		availability.setProfessional(professional);
		availability.setOrganization(organization);
		availability.setDate(dto.getDate());
		availability.setStartTime(dto.getStartTime());
		availability.setEndTime(dto.getEndTime());
		availability.setSlotDurationMinutes(dto.getSlotDurationMinutes());

		return toDto(availabilityRepository.save(availability));
	}

	@Transactional
	public AvailabilityDto modifyAvailability(UUID id, AvailabilityDto dto) {
		validateSchedule(dto);

		Availability availability = availabilityRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Availability not found"));

		if (dto.getProfessionalId() != null && !dto.getProfessionalId().equals(availability.getProfessional().getId())) {
			Professional professional = professionalRepository.findById(dto.getProfessionalId())
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Professional not found"));
			availability.setProfessional(professional);
		}

		if (dto.getOrganizationId() != null && !dto.getOrganizationId().equals(availability.getOrganization().getId())) {
			Organization organization = organizationRepository.findById(dto.getOrganizationId())
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organization not found"));
			availability.setOrganization(organization);
		}

		availability.setDate(dto.getDate());
		availability.setStartTime(dto.getStartTime());
		availability.setEndTime(dto.getEndTime());
		availability.setSlotDurationMinutes(dto.getSlotDurationMinutes());

		return toDto(availabilityRepository.save(availability));
	}

	@Transactional
	public String deleteAvailability(UUID id) {
		if (!availabilityRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Availability not found");
		}
		availabilityRepository.deleteById(id);
		return "Availability successfully deleted";
	}

	private void validateSchedule(AvailabilityDto dto) {
		if (dto.getDate() == null || dto.getStartTime() == null || dto.getEndTime() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date, startTime and endTime are required");
		}
		if (!dto.getStartTime().isBefore(dto.getEndTime())) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "startTime must be before endTime");
		}
		if (dto.getSlotDurationMinutes() == null || dto.getSlotDurationMinutes() <= 0) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "slotDurationMinutes must be greater than 0");
		}
	}

	private AvailabilityDto toDto(Availability availability) {
		AvailabilityDto dto = new AvailabilityDto();
		dto.setId(availability.getId());
		dto.setProfessionalId(availability.getProfessional().getId());
		dto.setOrganizationId(availability.getOrganization().getId());
		dto.setDate(availability.getDate());
		dto.setStartTime(availability.getStartTime());
		dto.setEndTime(availability.getEndTime());
		dto.setSlotDurationMinutes(availability.getSlotDurationMinutes());
		return dto;
	}
}
