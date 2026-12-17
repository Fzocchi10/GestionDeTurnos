package gestion.turnos.dto;

import java.util.UUID;

public class UserDto {
	private UUID id;
	private String username;
	private String rol;
	
	public UserDto(){};

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	};
	
	
}



