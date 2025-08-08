package myBuddy.repository.registration;

import org.springframework.data.jpa.repository.JpaRepository;

import myBuddy.entity.registration.Otp;

public interface OtpRepository extends JpaRepository<Otp, String>{

}
