package com.codegnan.exception;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
/**
* Standard API error response model for HMS
*/
@Getter
@AllArgsConstructor
public class ApiError {
	private final LocalDateTime timestamp; // when the error occurred
	private final int status;              // HTTP status code (e.g. 404)
	private final String error;             // error type/category
	private final String message;           // user-friendly message
	private final String path;              // API path
}
