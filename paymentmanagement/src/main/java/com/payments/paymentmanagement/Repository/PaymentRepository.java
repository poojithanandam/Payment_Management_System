package com.payments.paymentmanagement.Repository;
import com.payments.paymentmanagement.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<payments,Integer>{
    
}
