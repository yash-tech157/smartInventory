package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.DTO;

import java.time.LocalDateTime;

public class ErrorDetails {

	private LocalDateTime timestamp;
	private String message;
	private String errorCode;
	
	
	public ErrorDetails(LocalDateTime timestamp, String message, String errorCode) {
		this.timestamp = timestamp;
		this.message = message;
		this.errorCode = errorCode;
	}
}

