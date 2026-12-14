package gestion.turnos.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestion.turnos.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,UUID>{
	Optional<User> findById(UUID uuid);
	List<User> findAll();
	Optional<User> findByUsername(String username);
}
