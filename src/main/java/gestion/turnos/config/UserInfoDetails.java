package gestion.turnos.config;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import gestion.turnos.model.User;

public class UserInfoDetails implements UserDetails{
	private static final long serialVersionUID = 1L;

	private String username; // Changed from 'name' to 'username' for clarity
    private String password;
    private Collection<? extends GrantedAuthority> authorities;

    public UserInfoDetails(User userInfo) {
        this.username = userInfo.getUsername(); // Assuming 'email' is used as 'username'
        this.password = userInfo.getPassword();
        this.authorities = List.of(
                new SimpleGrantedAuthority(
                    "ROLE_" + userInfo.getRol().getName()
                )
            );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // Implement your logic if you need this
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // Implement your logic if you need this
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Implement your logic if you need this
    }

    @Override
    public boolean isEnabled() {
        return true; // Implement your logic if you need this
    }
}
