package gestion.turnos.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gestion.turnos.dto.LoginDto;
import gestion.turnos.dto.LoginResponseDto;
import gestion.turnos.model.Role;
import gestion.turnos.model.User;
import gestion.turnos.repository.RoleRepository;
import gestion.turnos.repository.UserRepository;


@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
    private PasswordEncoder encoder;

	@Autowired
    private JwtService jwtService;

	@Autowired
    private AuthenticationManager authenticationManager;

	public String createUser(LoginDto user) {
		boolean existsEmail = this.existsByEmail(user.getUsername());

		if(existsEmail) {
			return ("Email is already registered");
		} else {
			Role rolUser = roleRepository.findByName("PATIENT");
			User newUser = new User();
			newUser.setUsername(user.getUsername());
			newUser.setPassword(encoder.encode(user.getPassword()));
			newUser.setStatus(true);
			newUser.setRole(rolUser);
			userRepository.save(newUser);
			return("User registered successfully");
		}

	}

	public boolean existsByEmail(String email) {
		return userRepository.findByUsername(email).isPresent();
	}

	@Transactional(readOnly = true)	
	public LoginResponseDto login(LoginDto user) {
		User usuario = userRepository.findByUsername(user.getUsername())
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

		 Authentication authentication = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
	        );

		 if (authentication.isAuthenticated()) {
            String token = jwtService.generateToken(usuario);
            LoginResponseDto loginDto = new LoginResponseDto(token);
            return loginDto;
		 } else {
            throw new UsernameNotFoundException("Solicitud de usuario inválida");
		 }

	}
	
	@Transactional(readOnly=true)
	public User getUserByUsername(String username){
		return userRepository.findByUsername(username).orElse(null);
		 
	}
	
	@Transactional(readOnly=true)
	public Optional<User> getUser(UUID id) {
		Optional<User> user = userRepository.findById(id);
		return user;
	}

}
