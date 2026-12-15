package gestion.turnos.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID>{
	Optional<Appointment> findById(UUID uuid);
	List<Appointment> findByPatient_IdAndOrganization_Id(UUID patientId, UUID organizationId);
	List<Appointment> findByProfessional_IdAndOrganization_Id(UUID profesionalId, UUID organizartionId);
	List<Appointment> findByAppointmentDateAndOrganization_Id(LocalDate appointment_date, UUID organizationId);
}
