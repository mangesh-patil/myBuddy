package myBuddy.controller.registration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import myBuddy.dto.registration.LoginDto;
import myBuddy.dto.registration.UserDetailsDto;
import myBuddy.error.MyBuddyCustomException;
import myBuddy.service.registration.RegistrationService;

@RestController
@Slf4j
@Validated
@CrossOrigin
public class RegistrationController {
	@Autowired
	RegistrationService registrationService;
	
	@PostMapping(value="/postRegistration")
	public ResponseEntity<UserDetailsDto> postRegistration(@RequestBody @Valid UserDetailsDto jsonNode) throws MyBuddyCustomException{
		 return new ResponseEntity<UserDetailsDto>(registrationService.postRegistration(jsonNode),HttpStatus.OK);
	}
	
	@PostMapping(value="/login")
	public ResponseEntity<UserDetailsDto> loginApi(@RequestBody LoginDto jsonNode) throws MyBuddyCustomException{
		 return new ResponseEntity<UserDetailsDto>(registrationService.loginApi(jsonNode),HttpStatus.OK);
	}
	
	@GetMapping(value="/generateOtp/{email}")
	public Boolean generateOtp(@PathVariable String email) throws Exception{
		 return (registrationService.generateOtp(email));
	}
	
} 