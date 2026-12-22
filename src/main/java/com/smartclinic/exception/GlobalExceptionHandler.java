package com.smartclinic.exception;
import com.smartclinic.dto.ApiResponse;import org.springframework.http.*;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.web.bind.annotation.*;import java.util.NoSuchElementException;
@RestControllerAdvice public class GlobalExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<ApiResponse> badRequest(IllegalArgumentException e){return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));}
 @ExceptionHandler(NoSuchElementException.class) public ResponseEntity<ApiResponse> missing(NoSuchElementException e){return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<ApiResponse> invalid(MethodArgumentNotValidException e){return ResponseEntity.badRequest().body(ApiResponse.error("Please provide all required fields with valid values"));}
 @ExceptionHandler(Exception.class) public ResponseEntity<ApiResponse> general(Exception e){return ResponseEntity.status(500).body(ApiResponse.error("Unexpected server error"));}
}
