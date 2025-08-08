package myBuddy.dto.registration;

 import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserDetailsDto {
 
	private String firstName;
	private String lastName;
	@NotEmpty(message = "{email.absent}")
	@Email
	private String email;
	@NotEmpty(message = "{password.absent}")
	@Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!@#$%^&*(),.?\":{}|<>])[A-Za-z\\d!@#$%^&*(),.?\":{}|<>]{8,}$")
	private String password;
	private String geoTag;
}
