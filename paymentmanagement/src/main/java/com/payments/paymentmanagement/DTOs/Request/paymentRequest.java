package com.payments.paymentmanagement.DTOs.Request;
import java.math.BigDecimal;
import com.payments.paymentmanagement.Entity.PaymentStatus;
import jakarta.validation.constraints.NotNull;

public class paymentRequest {
    @NotNull(message="employee id is required")
    private int employee_id;
    private BigDecimal amount;
    private PaymentStatus status;
    public int getEmployeeId(){
        return employee_id;
    }
    public void setEmployeeId(int employee_id){
        this.employee_id=employee_id;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public void setAmount(BigDecimal amount){
        this.amount=amount;
    }
    public PaymentStatus getStatus(){
        return status;
    }
    public void setStatus(PaymentStatus status){
        this.status=status;
    }
}
