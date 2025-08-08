package myBuddy.serviceImpl.registration;

import java.time.LocalDateTime;
import java.util.Optional;

import org.hibernate.cfg.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import myBuddy.Utility.Utils;
import myBuddy.dto.registration.LoginDto;
import myBuddy.dto.registration.UserDetailsDto;
import myBuddy.entity.registration.Otp;
import myBuddy.entity.registration.UserDetails;
import myBuddy.error.MyBuddyCustomException;
import myBuddy.repository.registration.OtpRepository;
import myBuddy.repository.registration.UserDetailsRepo;
import myBuddy.service.registration.RegistrationService;

@Slf4j
@Service
public class RegistrationServiceImpl implements RegistrationService {

	@Autowired
	UserDetailsRepo userDetailsRepo;
	@Autowired
	ObjectMapper mapper;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	JavaMailSender mailSender;
	
	@Autowired
	OtpRepository otpRepository;
	@Override
	public UserDetailsDto postRegistration(UserDetailsDto jsonNode) throws MyBuddyCustomException {
			if(jsonNode!=null) {
				Optional<UserDetails> optional = userDetailsRepo.findByEmail(jsonNode.getEmail());
				if(optional.isPresent())throw new MyBuddyCustomException("EMAIL_PRESENT");
				jsonNode.setPassword(passwordEncoder.encode(jsonNode.getPassword()));
				UserDetails ud = mapper.convertValue(jsonNode, UserDetails.class);
				ud=userDetailsRepo.saveAndFlush(ud);
				return mapper.convertValue(ud,UserDetailsDto.class);
		 
			}
			return null;
	}

	@Override
	public UserDetailsDto loginApi(LoginDto loginDto) throws MyBuddyCustomException {
		UserDetails user=userDetailsRepo.findByEmail(loginDto.getEmail()).orElseThrow(()-> new MyBuddyCustomException("USER_UNAVAILABLE"));
		if(!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) throw new MyBuddyCustomException("INVALID_CREDENTIALS");
		return mapper.convertValue(user,UserDetailsDto.class);
	}

	@Override
	public Boolean generateOtp(String email) throws Exception {
		UserDetails user=userDetailsRepo.findByEmail(email).orElseThrow(()-> new MyBuddyCustomException("USER_UNAVAILABLE"));
		MimeMessage mm=mailSender.createMimeMessage();
		MimeMessageHelper helper=new MimeMessageHelper(mm,true);
		helper.setTo(email);
		helper.setSubject("OTP for login");
		StringBuilder otp=Utils.generateOtp();
		Otp o=otpRepository.findById(email).get();
		otpRepository.save(new Otp(otp,email,LocalDateTime.now()));
		helper.setText(Utils.otpText( otp.toString()),true);
		mailSender.send(mm);
		return true;
	}

}
