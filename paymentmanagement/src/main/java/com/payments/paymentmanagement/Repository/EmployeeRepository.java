package com.payments.paymentmanagement.Repository;
import com.payments.paymentmanagement.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employees,Integer>{
    //By extending JpaRepository, we get all the CRUD operations for free. We can also define custom queries here if needed.
    //save(), findAll(), findById(), deleteById(), existsById(), count()
}
