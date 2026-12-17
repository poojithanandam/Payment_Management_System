package com.payments.paymentmanagement.Service;
import org.springframework.stereotype.Service;
import com.payments.paymentmanagement.Repository.*;
import com.payments.paymentmanagement.DTOs.Request.paymentRequest;
import com.payments.paymentmanagement.DTOs.Response.PaymentResponse;
import com.payments.paymentmanagement.Entity.*;
import java.util.UUID;
import java.util.List;
import com.payments.paymentmanagement.Exception.Custom.ResourceNotFoundException;
import java.util.ArrayList;

@Service
public class PaymentService {
    private final EmployeeRepository employeeRepository;
    private final PaymentRepository paymentRepository;
    public PaymentService(EmployeeRepository employeeRepository,PaymentRepository paymentRepository){
        this.employeeRepository=employeeRepository;
        this.paymentRepository=paymentRepository;
    }
    public PaymentResponse addPayment(paymentRequest request){
        payments payment=new payments();
        Employees employee=employeeRepository.findById(request.getEmployeeId()).orElseThrow(()->new ResourceNotFoundException("payment not found "+request.getEmployeeId()));
        payment.setEmployees(employee);
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setAmount(request.getAmount());
        payment.setStatus(PaymentStatus.pending);
        payments savedPayment=paymentRepository.save(payment);
        PaymentResponse response=new PaymentResponse();
        response.setId(savedPayment.getId());
        response.setTransactionId(savedPayment.getTransactionId());
        response.setEmployeeId(savedPayment.getEmployees().getId());
        response.setPaymentDate(savedPayment.getPaymentDate());
        response.setAmount(savedPayment.getAmount());
        response.setStatus(savedPayment.getStatus());
        return response;
    }
    public List<PaymentResponse> getAllPayments(){
        List<payments> paymentList=paymentRepository.findAll();
        List<PaymentResponse> responses=new ArrayList<>();
        for(payments payment:paymentList){
            PaymentResponse response=new PaymentResponse();
            response.setId(payment.getId());
            response.setTransactionId(payment.getTransactionId());
            response.setEmployeeId(payment.getEmployees().getId());
            response.setPaymentDate(payment.getPaymentDate());
            response.setAmount(payment.getAmount());
            response.setStatus(payment.getStatus());
            responses.add(response);
        }
        return responses;
    }
    public PaymentResponse getPaymentbyId(int id){
        payments payment=paymentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("payment not found "+id));
        PaymentResponse response=new PaymentResponse();
        response.setId(payment.getId());
        response.setEmployeeId(payment.getEmployees().getId());
        response.setTransactionId(payment.getTransactionId());
        response.setPaymentDate(payment.getPaymentDate());
        response.setAmount(payment.getAmount());
        response.setStatus(payment.getStatus());
        return response;
    }
    public PaymentResponse updatePayment(int id,paymentRequest request){
        payments payment=paymentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("payment not found"+id));
        payment.setAmount(request.getAmount());
        payment.setStatus(request.getStatus());
        payments savedPayment=paymentRepository.save(payment);
        PaymentResponse response=new PaymentResponse();
        response.setId(savedPayment.getId());
        response.setEmployeeId(savedPayment.getEmployees().getId());
        response.setTransactionId(savedPayment.getTransactionId());
        response.setPaymentDate(savedPayment.getPaymentDate());
        response.setAmount(savedPayment.getAmount());
        response.setStatus(savedPayment.getStatus());
        return response;
    }
    public PaymentResponse patchPayment(int id, paymentRequest request){
        payments payment=paymentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("payment not found"+id));
        if(request.getAmount()!=null){
            payment.setAmount(request.getAmount());
        }
        if(request.getStatus()!=null){
            payment.setStatus(request.getStatus());
        }
        payments savedPayment=paymentRepository.save(payment);
        PaymentResponse response=new PaymentResponse();
        response.setId(savedPayment.getId());
        response.setTransactionId(savedPayment.getTransactionId());
        response.setEmployeeId(savedPayment.getEmployees().getId());
        response.setPaymentDate(savedPayment.getPaymentDate());
        response.setAmount(savedPayment.getAmount());
        response.setStatus(savedPayment.getStatus());
        return response;
    }
    public void deletePayment(int id){
        payments payment=paymentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("payment not found"+id));
        paymentRepository.delete(payment);
    }
}
