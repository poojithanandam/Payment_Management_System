package com.payments.paymentmanagement.Entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name="payments")
public class payments {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY) // IDENTITY = database generates ID using auto-increment
    private int id;
    @Column(unique=true)
    private String transaction_id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="employee_id",nullable=false)
    private Employees employees;
    @CreationTimestamp
    private LocalDateTime payment_date;
    @Column(precision=10,scale=2)
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)// it stores enum values as strings in the database instead of ordinal values like 0,1,2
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
    public Employees getEmployees(){
        return employees;
    }
    public void setEmployees(Employees employees){
        this.employees=employees;
    }
}
