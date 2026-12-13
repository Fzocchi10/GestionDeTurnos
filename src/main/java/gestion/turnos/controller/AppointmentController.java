package gestion.turnos.controller;

import java.time.LocalDate;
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

import gestion.turnos.model.Appointment;
import gestion.turnos.service.AppointmentService;


@RestController
@RequestMapping("/appointment")
public class AppointmentController {
	@Autowired
	private AppointmentService appointmentService;
	
	@GetMapping("/{id}")
	public Appointment getAppointment(@PathVariable String id) {
		return appointmentService.getAppointment(id)
				.orElseThrow(() -> new RuntimeException("Appointment not found"));
	}
	
	@GetMapping("/{patient}/{organization}")
	public List<Appointment> getAppointmentByPatient(@PathVariable String patient, @PathVariable String organization){
		return appointmentService.getAppointmentByPatient(patient, organization);
	}
	
	@GetMapping("/professional/{organization}")
	public List<Appointment> getAppointmentByProfesional(@PathVariable String professional,@PathVariable String organization){
		return appointmentService.getAppointmentByProfessional(professional,organization);
	}
	
	@GetMapping("/{date}/{organization}")
	public List<Appointment> getAppointmentByDate(@PathVariable LocalDate date, @PathVariable String organization){
		return appointmentService.getAppointmentByDate(date, organization);
	}
	
	@PostMapping()
	public String createAppointment(@RequestBody Appointment appointment) {
		return appointmentService.createAppointment(appointment);
	}
	
	@PutMapping("/{id}")
	public String modifyAppointment(@PathVariable Appointment appointment) {
		return appointmentService.modifyAppointment(appointment);
	}
	
	@DeleteMapping("/id")
	public String deleteAppointment(@PathVariable UUID id) {
		return appointmentService.deleteAppointment(id);
	}
}
