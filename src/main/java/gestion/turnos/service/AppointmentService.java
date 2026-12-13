package gestion.turnos.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestion.turnos.model.Appointment;
import gestion.turnos.repository.AppointmentRepository;
import jakarta.transaction.Transactional;

@Service
public class AppointmentService {

	@Autowired
	private AppointmentRepository appointmentRepository;
	
	@Transactional
	public Optional<Appointment> getAppointment(String id) {
		Optional<Appointment> appointment = appointmentRepository.findById(id);
		return appointment;
	}
	
	@Transactional
	public List<Appointment> getAppointmentByPatient(String idPatient,String organization) {
		List<Appointment> appointmentByPatient = appointmentRepository.findByPatientIdAndOrganization(idPatient, organization);
		return appointmentByPatient;
	}
	
	@Transactional
	public List<Appointment> getAppointmentByProfessional(String idProfessional, String organization) {
		List<Appointment> appointmentByProfessional = appointmentRepository.findByProfessionalIdAndOrganizationId(idProfessional, organization);
		return appointmentByProfessional;
	}
	
	@Transactional
	public List<Appointment> getAppointmentByDate(LocalDate date, String organization) {
		List<Appointment> appointmentByDate = appointmentRepository.findByAppointmentDateAndOrganizationId(date, organization);
		return appointmentByDate;
	}
	
	@Transactional
	public String modifyAppointment(Appointment appointment) {
		Optional<Appointment> a = appointmentRepository.findById(appointment.getId());
		
		if(!a.isPresent()){
			return ("Appointment not found");
		}
		
		a.get().setPatient(appointment.getPatient());
		a.get().setProfessional(appointment.getProfessional());
		a.get().setOrganization(appointment.getOrganization());
		a.get().setAppointment_date(appointment.getAppointment_date());
		a.get().setStart_time(appointment.getStart_time());
		a.get().setEnd_time(appointment.getEnd_time());
		a.get().setRegistration_date(LocalDateTime.now());
		
		appointmentRepository.save(a.get());
		
		return("Appointment successfully modified");
		
		
	}
	
	@Transactional
	public String deleteAppointment(UUID id) {
		appointmentRepository.deleteById(id);
		return ("Appointment successfully deleted");
	}
	
	@Transactional
	public String createAppointment(Appointment appointment) {
		Appointment a = new Appointment();
		a.setPatient(appointment.getPatient());
		a.setProfessional(appointment.getProfessional());
		a.setOrganization(appointment.getOrganization());
		a.setAppointment_date(appointment.getAppointment_date());
		a.setStart_time(appointment.getStart_time());
		a.setEnd_time(appointment.getEnd_time());
		a.setRegistration_date(LocalDateTime.now());
		
		appointmentRepository.save(a);
		return ("Appointment successfully registered");
	}
	
	
}
