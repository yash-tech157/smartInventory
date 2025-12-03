package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.exception;

import java.time.LocalDateTime;

public class ErrorDetails {
	
	private LocalDateTime timestamp;
	private String message;
	private String errorCode;
	private String path;
	
	
	public ErrorDetails(LocalDateTime timeStamp, String message, String errorCode, String path) {
		this.timestamp = timestamp;
		this.message = message;
		this.errorCode = errorCode;
		this.path = path;
		
	}

	public LocalDateTime getTimeStamp () {return timestamp;}
	
	public void setTimeStamp (LocalDateTime timestamp) {this.timestamp = timestamp;}
	
	public void setTimestamp(LocalDateTime timeStamp) {this.timestamp = timestamp;}
	public String getMessage() {return message;}
	
	public void setMessage(String message) {this.message = message;}
	public String getErrorCode(String errorCode) {return this.errorCode = errorCode;}
	public String getPath() {return path;}
	
	public void setPath(String path) {this.path = path;}
	
}
