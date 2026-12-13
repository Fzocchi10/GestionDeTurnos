package gestion.turnos.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.Professional;


@Repository
public interface  ProfessionalRepository extends JpaRepository<Professional, UUID>{
	
	Optional<Professional> findById(String id);
	List<Professional> findByLastnameAndOrganizationId(String lastname, String organizationId);
	List<Professional> findByOrganizationId(String organizationId);
}
