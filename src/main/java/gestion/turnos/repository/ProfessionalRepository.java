package gestion.turnos.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.Professional;


@Repository
public interface  ProfessionalRepository extends JpaRepository<Professional, UUID>{
	
	Optional<Professional> findById(UUID id);
	List<Professional> findByLastnameAndOrganizationId(String lastname, UUID organizationId);
	List<Professional> findByOrganizationId(UUID organizationId);
}
