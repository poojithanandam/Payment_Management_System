package com.payments.paymentmanagement.DTOs.Response;
import com.payments.paymentmanagement.Entity.PaymentStatus;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "employeeId",
    "transactionId",
    "paymentDate",
    "amount",
    "status"
})
public class PaymentResponse {
    private int id;
    private String transaction_id;
    private int employee_id;
    private LocalDateTime payment_date;
    private BigDecimal amount;
    private PaymentStatus status;
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public String getTransactionId(){
        return transaction_id;
    }
    public void setTransactionId(String transaction_id){
        this.transaction_id=transaction_id;
    }
    public int getEmployeeId(){
        return employee_id;
    }
    public void setEmployeeId(int employee_id){
        this.employee_id=employee_id;
    }
    public LocalDateTime getPaymentDate(){
        return payment_date;
    }
    public void setPaymentDate(LocalDateTime payment_date){
        this.payment_date=payment_date;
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
