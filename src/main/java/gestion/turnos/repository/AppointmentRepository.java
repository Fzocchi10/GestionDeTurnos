package gestion.turnos.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.Appointment;
import gestion.turnos.model.Patient;
import gestion.turnos.model.Professional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID>{
	Optional<Appointment> findById(String id);
	List<Appointment> findByPatientIdAndOrganization(String patientId, String organizationId);
	List<Appointment> findByProfessionalIdAndOrganizationId(String profesionalId, String organizartionId);
	List<Appointment> findByAppointmentDateAndOrganizationId(LocalDate appointment_date, String organizationId);
	
}
