package com.payments.paymentmanagement.Service;
import org.springframework.stereotype.Service;
import com.payments.paymentmanagement.Repository.EmployeeRepository;
import com.payments.paymentmanagement.DTOs.Request.*;
import com.payments.paymentmanagement.DTOs.Response.*;
import com.payments.paymentmanagement.Entity.*;
import java.util.List;
import com.payments.paymentmanagement.Exception.Custom.ResourceNotFoundException;
import java.util.ArrayList;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
    public EmployeeResponse addEmployee(EmployeeRequest request){
        Employees employee=new Employees();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        Employees savedEmployee=employeeRepository.save(employee);
        EmployeeResponse response=new EmployeeResponse();
        response.setId(savedEmployee.getId());
        response.setName(savedEmployee.getName());
        response.setEmail(savedEmployee.getEmail());
        response.setSalary(savedEmployee.getSalary());
        response.setCreatedAt(savedEmployee.getCreatedAt());
        response.setUpdatedAt(savedEmployee.getUpdatedAt());
        return response;
    }
    public List<EmployeeResponse> getAllEmployees(){
        List<Employees> employees=employeeRepository.findAll();
        List<EmployeeResponse> responses=new ArrayList<>();
        for(Employees employee:employees){
            EmployeeResponse response=new EmployeeResponse();
            response.setId(employee.getId());
            response.setName(employee.getName());
            response.setEmail(employee.getEmail());
            response.setSalary(employee.getSalary());
            response.setCreatedAt(employee.getCreatedAt());
            response.setUpdatedAt(employee.getUpdatedAt());
            responses.add(response);
        }
        return responses;
    }
    public EmployeeResponse EmployeeById(int id){
        Employees employee=employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found"+id));
        EmployeeResponse response=new EmployeeResponse();
        response.setId(employee.getId());
        response.setName(employee.getName());
        response.setEmail(employee.getEmail());
        response.setSalary(employee.getSalary());
        response.setCreatedAt(employee.getCreatedAt());
        response.setUpdatedAt(employee.getUpdatedAt());
        return response;
    }
    public EmployeeResponse updateEmployee(int id,EmployeeRequest request){
        Employees employee=employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("employee not found"+id));
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        Employees savedEmployee=employeeRepository.save(employee);
        EmployeeResponse response=new EmployeeResponse();
        response.setId(savedEmployee.getId());
        response.setName(savedEmployee.getName());
        response.setEmail(savedEmployee.getEmail());
        response.setSalary(savedEmployee.getSalary());
        response.setCreatedAt(savedEmployee.getCreatedAt());
        response.setUpdatedAt(savedEmployee.getUpdatedAt());
        return response;
    }
    public EmployeeResponse patchEmployee(int id, EmployeeRequest request){
        Employees employee=employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("employee not found"+id));
        if(request.getName()!=null){
            employee.setName(request.getName());
        }
        if(request.getEmail()!=null){
            employee.setName(request.getEmail());
        }
        if(request.getSalary()!=null){
            employee.setSalary(request.getSalary());
        }
        Employees savedEmployee=employeeRepository.save(employee);
        EmployeeResponse response=new EmployeeResponse();
         response.setId(savedEmployee.getId());
        response.setName(savedEmployee.getName());
        response.setEmail(savedEmployee.getEmail());
        response.setSalary(savedEmployee.getSalary());
        response.setCreatedAt(savedEmployee.getCreatedAt());
        response.setUpdatedAt(savedEmployee.getUpdatedAt());
        return response;
    }
    public void deleteEmployee(int id){
        Employees employee=employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("employee not found"+id));
        employeeRepository.delete(employee);
    }
}
