package gestion.turnos.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestion.turnos.model.Professional;
import gestion.turnos.model.User;
import gestion.turnos.repository.ProfessionalRepository;
import gestion.turnos.repository.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class ProfessionalService {
	
	@Autowired
	private ProfessionalRepository professionalRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public Optional<Professional> getProfessional(UUID id) {
		Optional<Professional> p = professionalRepository.findById(id);
		return p;
	}

	public List<Professional> getProfessionalByLastname(String lastname, UUID organization) {
		List<Professional> pLastname = professionalRepository.findDistinctByOrganizations_Organization_IdAndLastnameContainingIgnoreCase(organization, lastname);
		return pLastname;
	}
	
	public List<Professional> getProfessionalByOrganization(UUID organization) {
		List<Professional> pLastname = professionalRepository.findDistinctByOrganizations_Organization_Id(organization);
		return pLastname;
	}
	
	@Transactional
	public String createProfessional(Professional professional) {
		Optional<User> u = userRepository.findById(professional.getUser().getId());
		
		if(!u.isPresent()) {
			return "User does not exist";
		}
		
		Professional p = new Professional();
		p.setLastname(professional.getLastname());
		p.setName(professional.getName());
		p.setEmail(professional.getEmail());
		p.setLicenseNumber(professional.getLicenseNumber());
		p.setPhone(professional.getPhone());
		p.setUser(u.get());
		professionalRepository.save(p);
		return ("Professional successfully registered");
	}

	public String modifyProfessional(Professional professional) {
		Optional<Professional> p = professionalRepository.findById(professional.getId());
		
		if(!p.isPresent()){
			return ("Professional not found");
		}
		
		p.get().setLastname(professional.getLastname());
		p.get().setName(professional.getName());
		p.get().setEmail(professional.getEmail());
		p.get().setLicenseNumber(professional.getLicenseNumber());
		p.get().setPhone(professional.getPhone());
		
		professionalRepository.save(p.get());
		
		return("Professional successfully modified");
	}

	public String deleteProfessional(UUID id) {
		professionalRepository.deleteById(id);
		return ("Professional successfully deleted");
	}
	
	
}
