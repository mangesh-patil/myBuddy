package myBuddy.error;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorInfo {

	private String message;
	private Integer code;
	private LocalDateTime timestamp;
}
