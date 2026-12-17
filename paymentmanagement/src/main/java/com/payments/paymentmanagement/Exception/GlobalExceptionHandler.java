package com.payments.paymentmanagement.Exception;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.payments.paymentmanagement.Exception.Custom.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.LinkedHashMap;
import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice// this annotation handles exceptions globally across your REST Controllers
//HttpServletRequest represents the incoming HTTP request from the client
//getReasonPhrase() returns the standard description of HTTP status
//getBindingResult() container holding all validation results
//getFieldErrors() retrieves validation errors related to individual field
public class GlobalExceptionHandler { 
    @ExceptionHandler(ResourceNotFoundException.class)//when ResourceNotFound Exception occurs execute this method
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request){
        return buildResponse(HttpStatus.NOT_FOUND,ex.getMessage(),request,null);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleNotValid(MethodArgumentNotValidException ex,HttpServletRequest request){
        Map<String,String> errors=new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->errors.putIfAbsent(error.getField(),error.getDefaultMessage()));
        return buildResponse(HttpStatus.BAD_REQUEST,"Validation failed",request,errors);
    }

    public ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String message, HttpServletRequest request,Map<String,String> validationErrors){
        ErrorResponse response=new ErrorResponse(LocalDateTime.now(),status.value(),status.getReasonPhrase(),message,request.getRequestURI(),validationErrors);
        return ResponseEntity.status(status).body(response);
    }
}
