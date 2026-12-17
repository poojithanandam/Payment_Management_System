package com.payments.paymentmanagement.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.payments.paymentmanagement.Service.PaymentService;
import com.payments.paymentmanagement.DTOs.Response.PaymentResponse;
import com.payments.paymentmanagement.DTOs.Request.paymentRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }
    @PostMapping
    public ResponseEntity<PaymentResponse> addPayment(@RequestBody paymentRequest request){
        PaymentResponse response=paymentService.addPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping 
    public ResponseEntity<List<PaymentResponse>> getAllPayments(){
        List<PaymentResponse> response=paymentService.getAllPayments();
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentbyId(@PathVariable int id){
        PaymentResponse response=paymentService.getPaymentbyId(id);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponse> updatePayment(@PathVariable int id,@Valid @RequestBody paymentRequest request){
        PaymentResponse response=paymentService.updatePayment(id,request);
        return ResponseEntity.ok(response);
    }
    @PatchMapping("/{id}") 
    public ResponseEntity<PaymentResponse> patchPayment(@PathVariable int id,@Valid @RequestBody paymentRequest request){
        PaymentResponse response=paymentService.patchPayment(id,request);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}") 
    public ResponseEntity<Void> deletePayment(@PathVariable int id){
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
}
