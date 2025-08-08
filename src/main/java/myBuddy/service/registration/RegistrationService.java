package myBuddy.service.registration;

import org.springframework.stereotype.Service;

import myBuddy.dto.registration.LoginDto;
import myBuddy.dto.registration.UserDetailsDto;
import myBuddy.error.MyBuddyCustomException;

@Service
public interface RegistrationService {

	UserDetailsDto postRegistration(UserDetailsDto jsonNode) throws MyBuddyCustomException;

 	UserDetailsDto loginApi(LoginDto loginDto) throws MyBuddyCustomException ;

	Boolean generateOtp(String email) throws  Exception;

}
