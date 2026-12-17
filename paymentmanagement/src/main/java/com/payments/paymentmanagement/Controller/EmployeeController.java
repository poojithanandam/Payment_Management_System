package com.payments.paymentmanagement.Controller;
import org.springframework.web.bind.annotation.*;
import com.payments.paymentmanagement.Service.EmployeeService;
import com.payments.paymentmanagement.DTOs.Request.EmployeeRequest;
import com.payments.paymentmanagement.DTOs.Response.EmployeeResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }
    @PostMapping
    //ResponseEntity is a spring class used to represent the complete HTTP response. status code, headers, body.
    public ResponseEntity<EmployeeResponse> addEmployee(@Valid @RequestBody EmployeeRequest request){
        EmployeeResponse response=employeeService.addEmployee(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees(){
        List<EmployeeResponse> response=employeeService.getAllEmployees();
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> EmployeeById(@PathVariable int id){
        EmployeeResponse response=employeeService.EmployeeById(id);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updatedEmployee(@PathVariable int id,@RequestBody EmployeeRequest request){
        EmployeeResponse response=employeeService.updateEmployee(id,request);
        return ResponseEntity.ok(response);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeResponse> pathEmployee(@PathVariable int id,@RequestBody EmployeeRequest request){
        EmployeeResponse response=employeeService.patchEmployee(id,request);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();// return 204 no content
    }
}
