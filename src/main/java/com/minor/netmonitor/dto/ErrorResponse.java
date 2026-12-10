package com.minor.netmonitor.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {

	private int status;
	private String error;
	private String message;
	private LocalDateTime timeStamp;
	private Map<String, String> details;
	/**
	 * @param status
	 * @param error
	 * @param message
	 * @param timeStamp
	 * @param details
	 */
	public ErrorResponse(int status, String error, String message,
			Map<String, String> details) {
		this.status = status;
		this.error = error;
		this.message = message;
		this.timeStamp = LocalDateTime.now();
		this.details = details;
	}
	/**
	 * @return the status
	 */
	public int getStatus() {
		return status;
	}
	/**
	 * @return the error
	 */
	public String getError() {
		return error;
	}
	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}
	/**
	 * @return the timeStamp
	 */
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	/**
	 * @return the details
	 */
	public Map<String, String> getDetails() {
		return details;
	}
	
	
}
