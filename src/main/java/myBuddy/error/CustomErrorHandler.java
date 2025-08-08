package myBuddy.error;

import java.time.LocalDateTime;
import java.util.stream.Collector;
import java.util.stream.Collectors;

 import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

 
@RestControllerAdvice
public class CustomErrorHandler {

	@Autowired
	Environment env;
	
	@ExceptionHandler()
	public ResponseEntity<ErrorInfo> handleGeneralException(Exception e){
		ErrorInfo error=new ErrorInfo(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR.value(),LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorInfo> validationExpcetionHandler(MethodArgumentNotValidException e){
		ErrorInfo error=new ErrorInfo(e.getAllErrors().stream().map(ObjectError::getDefaultMessage).collect(Collectors.joining(", ")),HttpStatus.INTERNAL_SERVER_ERROR.value(),LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
		
	}
	
	@ExceptionHandler(MyBuddyCustomException.class)
	public ResponseEntity<ErrorInfo> validationExpcetionHandler(MyBuddyCustomException e){
		ErrorInfo error=new ErrorInfo(env.getProperty(e.getMessage()),HttpStatus.INTERNAL_SERVER_ERROR.value(),LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
		
	}
}
