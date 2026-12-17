package gestion.turnos.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
	List<Patient> findByOrganization_Id(UUID organizationId);
	List<Patient> findByOrganization_IdAndStatusTrue(UUID organizationId);
	Optional<Patient> findByNationalIdAndOrganization_Id(String nationalId, UUID organizationId);
	List<Patient> findByOrganization_IdAndLastnameContainingIgnoreCase(UUID organizationId, String lastname);
}
