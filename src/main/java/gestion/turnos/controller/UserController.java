package gestion.turnos.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import gestion.turnos.dto.LoginDto;
import gestion.turnos.dto.LoginResponseDto;
import gestion.turnos.dto.UserDto;
import gestion.turnos.model.User;
import gestion.turnos.service.UserService;

@RestController
@RequestMapping("/login")
public class UserController {

	@Autowired
	private UserService userService;

	/*
	@Autowired
	private RoleService roleService;
	*/

	@PostMapping("/register")
    public String registerUser(@RequestBody LoginDto user) {
        return userService.createUser(user);
    }

	@PostMapping("/generateToken")
	public LoginResponseDto login(@RequestBody LoginDto user) {
		return userService.login(user);
	}
	
	@GetMapping("/getUser/{id}")
	public UserDto getUser (@PathVariable UUID id) {
		User user = userService.getUser(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
		
		UserDto userDto = new UserDto();
		userDto.setId(user.getId());
		userDto.setRol(user.getRol().getName());
		userDto.setUsername(user.getUsername());
		
		return userDto;
	}
}

