package gestion.turnos.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.Organization;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, UUID> {
	List<Organization> findByStatusTrue();
	List<Organization> findByNameContainingIgnoreCase(String name);
	boolean existsByNameIgnoreCase(String name);
}
