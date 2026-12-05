package gestion.turnos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestion.turnos.dto.LoginDto;
import gestion.turnos.dto.LoginResponseDto;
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
	public UserDto
}

