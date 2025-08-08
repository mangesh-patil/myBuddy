package myBuddy.repository.registration;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myBuddy.entity.registration.UserDetails;

public interface UserDetailsRepo extends JpaRepository<UserDetails, Long>{
	public Optional<UserDetails> findByEmail(String email);
}
