package gestion.turnos.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import gestion.turnos.dto.LoginDto;
import gestion.turnos.dto.OrganizationDto;
import gestion.turnos.model.Organization;
import gestion.turnos.model.User;
import gestion.turnos.repository.OrganizationRepository;

@Service
public class OrganizationService {

	@Autowired
	private OrganizationRepository organizationRepository;
	
	@Autowired
	private UserService userService;

	@Transactional(readOnly = true)
	public List<OrganizationDto> getAllOrganizations() {
		return organizationRepository.findAll().stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional(readOnly = true)
	public List<OrganizationDto> getActiveOrganizations() {
		return organizationRepository.findByStatusTrue().stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional(readOnly = true)
	public OrganizationDto getOrganization(UUID id) {
		Organization organization = organizationRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organization not found"));
		return toDto(organization);
	}

	@Transactional(readOnly = true)
	public List<OrganizationDto> searchByName(String name) {
		return organizationRepository.findByNameContainingIgnoreCase(name).stream()
				.map(this::toDto)
				.toList();
	}

	@Transactional
	public OrganizationDto createOrganization(OrganizationDto dto) {
		if (organizationRepository.existsByNameIgnoreCase(dto.getName())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Organization already exists");
		}
		
		
		User user = userService.createUser(new LoginDto(dto.getUsername(),dto.getPassword(),dto.getRole()));
		
		Organization organization = new Organization();
		organization.setName(dto.getName());
		organization.setBusinessType(dto.getBusinessType());
		organization.setStatus(dto.getStatus() != null ? dto.getStatus() : true);
		organization.setRegistrationDate(LocalDateTime.now());
		organization.setUser(user);

		return toDto(organizationRepository.save(organization));
	}

	@Transactional
	public OrganizationDto modifyOrganization(UUID id, OrganizationDto dto) {
		Organization organization = organizationRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Organization not found"));

		organization.setName(dto.getName());
		organization.setBusinessType(dto.getBusinessType());
		if (dto.getStatus() != null) {
			organization.setStatus(dto.getStatus());
		}

		return toDto(organizationRepository.save(organization));
	}

	@Transactional
	public String deleteOrganization(UUID id) {
		if (!organizationRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Organization not found");
		}
	
		organizationRepository.deleteById(id);
		return "Organization successfully deleted";
	}

	private OrganizationDto toDto(Organization organization) {
		OrganizationDto dto = new OrganizationDto();
		dto.setId(organization.getId());
		dto.setName(organization.getName());
		dto.setBusinessType(organization.getBusinessType());
		dto.setStatus(organization.getStatus());
		dto.setRegistrationDate(organization.getRegistrationDate());
		dto.setUsername(organization.getUser().getUsername());
		
		return dto;
	}
}
