package com.payments.paymentmanagement.Exception;
import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;//http status code
    private String error;
    private String message;//ex.getMessage() inherited from RuntimeException
    private String path;//API Endpoint
    private Map<String,String> validationErrors;
    public ErrorResponse(LocalDateTime timestamp, int status, String error, String message, String path, Map<String,String> validationErrors){ 
        this.timestamp=timestamp;
        this.status=status;
        this.error=error;
        this.message=message;
        this.path=path;
        this.validationErrors=validationErrors;
    }
    public LocalDateTime getTimestamp(){
        return timestamp;
    }
    public int getStatus(){
        return status;
    }
    public String getError(){
        return error;
    }
    public String getMessage(){
        return message;
    }
    public String getPath(){
        return path;
    }
    public Map<String,String> getValidationErrors(){
        return validationErrors;
    }
}
