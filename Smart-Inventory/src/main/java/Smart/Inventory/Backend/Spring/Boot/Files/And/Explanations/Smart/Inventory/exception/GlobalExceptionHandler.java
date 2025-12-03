package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	  @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<ErrorDetails> handleNotFound(ResourceNotFoundException ex, HttpServletRequest req) {
	        ErrorDetails details = new ErrorDetails(LocalDateTime.now(), ex.getMessage(), "RESOURCE_NOT_FOUND", req.getRequestURI());
	        return new ResponseEntity<>(details, HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(BadRequestException.class)
	    public ResponseEntity<ErrorDetails> handleBadRequest(BadRequestException ex, HttpServletRequest req) {
	        ErrorDetails details = new ErrorDetails(LocalDateTime.now(), ex.getMessage(), "BAD_REQUEST", req.getRequestURI());
	        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ErrorDetails> handleGlobal(Exception ex, HttpServletRequest req) {
	        // log the exception server-side (you can replace println with a logger)
	        ex.printStackTrace();
	        ErrorDetails details = new ErrorDetails(LocalDateTime.now(), "Internal server error", "INTERNAL_SERVER_ERROR", req.getRequestURI());
	        return new ResponseEntity<>(details, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	
}
