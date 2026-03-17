package hcl.springboot.musicstream.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import hcl.springboot.musicstream.exception.ArtistException;
import hcl.springboot.musicstream.exception.TrackException;
import hcl.springboot.musicstream.model.ErrorResponse;
import lombok.RequiredArgsConstructor;

@RestControllerAdvice
public class GlobalException {
	
	
	

	@ExceptionHandler(exception = ArtistException.class)
	public ResponseEntity<ErrorResponse> Artistexception(ArtistException ae){
		ErrorResponse er = new ErrorResponse();
		er.setStatus(HttpStatus.NOT_FOUND.value());
		er.setMessage(ae.getMessage());
		er.setTimestamp(LocalDateTime.now());
		return ResponseEntity.badRequest().body(er);
	}
	@ExceptionHandler(exception = TrackException.class)
	public ResponseEntity<ErrorResponse> Trackexception(TrackException te){
		ErrorResponse er = new ErrorResponse();
		er.setStatus(HttpStatus.NOT_FOUND.value());
		er.setMessage(te.getMessage());
		er.setTimestamp(LocalDateTime.now());
		return ResponseEntity.badRequest().body(er);
	}
}
