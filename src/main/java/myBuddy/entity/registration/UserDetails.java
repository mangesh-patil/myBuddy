package myBuddy.entity.registration;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "user_details")
@Data
@EqualsAndHashCode(callSuper=true)
public class UserDetails extends Auditable<String>{
	@Id
	@Column(name="user_id")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="user_seq")
	@SequenceGenerator(name = "user_seq",allocationSize = 1,sequenceName = "user_sequence")
	private Long id;
	@Column(name="first_name")
	private String firstName;
	@Column(name="email",unique = true)
	private String email;
	@Column(name="last_name")
	private String lastName;
	@Column(name="geo_tag")
	private String geoTag;
	@Column(name="password")
	private String password;
	
}
