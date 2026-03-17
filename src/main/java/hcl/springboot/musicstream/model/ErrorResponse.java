package hcl.springboot.musicstream.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorResponse {

	private int status;
	private String message;
	private LocalDateTime timestamp;
}
