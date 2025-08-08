package myBuddy.entity.registration;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "otp")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Otp {

	@Column(name = "otp")
	private StringBuilder otp;
	@Id
	@Column(name = "email")
	private String email;
	@Column(name = "expiry")
	private LocalDateTime expiry;
}
