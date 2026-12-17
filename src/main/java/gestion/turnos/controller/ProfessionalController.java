package gestion.turnos.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion.turnos.model.Professional;
import gestion.turnos.service.ProfessionalService;

@RestController
@RequestMapping("/professional")
public class ProfessionalController {
	
	@Autowired
	private ProfessionalService professionalService;
	
	@GetMapping("/{id}")
	public Professional getProfessional(@PathVariable UUID id) {
		return professionalService.getProfessional(id)
				.orElseThrow(() -> new RuntimeException("Professional not found"));
	}
	
	@GetMapping("/organization/{organization}")
	public List<Professional> getProfessionalByOrganization(@PathVariable UUID organization ) {
		return professionalService.getProfessionalByOrganization(organization);
	}
	
	@GetMapping("/{lastname}/{organization}")
	public List<Professional> getProfessionalByLastname(@PathVariable String lastname,@PathVariable UUID organization ) {
		return professionalService.getProfessionalByLastname(lastname, organization);
	}
	
	@PostMapping()
	public String createProfessional(@RequestBody Professional professional) {
		return professionalService.createProfessional(professional);
	}
	
	@PutMapping("/{id}")
	public String modifyProfessional(@PathVariable Professional professional) {
		return professionalService.modifyProfessional(professional);
	}
	
	@DeleteMapping("/{id}")
	public String deleteProfessional(@PathVariable UUID id) {
		return professionalService.deleteProfessional(id);
	}
	
}
