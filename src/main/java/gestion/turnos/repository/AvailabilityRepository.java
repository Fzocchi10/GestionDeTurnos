package gestion.turnos.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.Availability;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, UUID> {
	List<Availability> findByProfessional_IdAndOrganization_Id(UUID professionalId, UUID organizationId);
	List<Availability> findByProfessional_IdAndOrganization_IdAndDate(UUID professionalId, UUID organizationId, LocalDate date);
	List<Availability> findByOrganization_IdAndDate(UUID organizationId, LocalDate date);
	List<Availability> findByProfessional_IdAndDateBetween(UUID professionalId, LocalDate startDate, LocalDate endDate);
}
