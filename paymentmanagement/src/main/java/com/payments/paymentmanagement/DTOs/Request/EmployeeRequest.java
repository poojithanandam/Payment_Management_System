//DTO = Data Transfer Object
//We don't want the client to send the database generated id, createdAt and updatedAt.
package com.payments.paymentmanagement.DTOs.Request;
import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Email;

public class EmployeeRequest {
    @NotBlank(message="Employee name is required")
    @Size(min=3,max=100,message="name must contain 3 to 100 characters")
    private String name;
    @Email(message="email is required")
    private String email;
    @Positive(message="Salary must be greater than zero")
    private BigDecimal salary;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public BigDecimal getSalary(){
        return salary;
    }
    public void setSalary(BigDecimal salary){
        this.salary=salary;
    }
}
