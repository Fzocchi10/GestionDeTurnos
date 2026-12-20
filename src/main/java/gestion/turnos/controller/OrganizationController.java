package gestion.turnos.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import gestion.turnos.dto.OrganizationDto;
import gestion.turnos.service.OrganizationService;

@RestController
@RequestMapping("/organization")
public class OrganizationController {

	@Autowired
	private OrganizationService organizationService;

	@GetMapping
	@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
	public List<OrganizationDto> getAllOrganizations() {
		return organizationService.getAllOrganizations();
	}
	
	@GetMapping("/active")
	@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
	public List<OrganizationDto> getActiveOrganizations() {
		return organizationService.getActiveOrganizations();
	}

	@GetMapping("/search")
	@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
	public List<OrganizationDto> searchByName(@RequestParam String name) {
		return organizationService.searchByName(name);
	}

	@GetMapping("/{id}")
	public OrganizationDto getOrganization(@PathVariable UUID id) {
		return organizationService.getOrganization(id);
	}

	@PostMapping
	@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
	public ResponseEntity<OrganizationDto> createOrganization(@RequestBody OrganizationDto dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(organizationService.createOrganization(dto));
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
	public OrganizationDto modifyOrganization(@PathVariable UUID id, @RequestBody OrganizationDto dto) {
		return organizationService.modifyOrganization(id, dto);
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasAnyRole('SUPER_ADMIN')")
	public String deleteOrganization(@PathVariable UUID id) {
		return organizationService.deleteOrganization(id);
	}
}
