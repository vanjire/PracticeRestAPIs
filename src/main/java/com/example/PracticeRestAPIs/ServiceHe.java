package com.example.PracticeRestAPIs;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PracticeRestAPIs.Exceptions.ResourceNotFoundException;
import com.example.PracticeRestAPIs.enums.TaskStatus;

@Service
public class ServiceHe {
	@Autowired 
	private EmployeeRepo employeeRepo;
	public DTOEmployee save(DTOEmployee e) {
		Employee ne=new Employee();
		ne.setAssignedTo(e.getAssignedTo());
		ne.setCreatedAt(LocalDateTime.now());
		ne.setDescription(e.getDescription());
		ne.setDueDate(e.getDueDate());
		ne.setPriority(e.getPriority());
		ne.setStatus(e.getStatus());
		ne.setTitle(e.getTitle());
		employeeRepo.save(ne);
		return e;
	}
	public Employee getEmployee(Long id){
		Employee e=employeeRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee Not Found"));
		return e;
	}
	public Employee  update(Long id,TaskStatus status) {
		Employee e=employeeRepo.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Employee Not Found"));
		e.setStatus(status);
		employeeRepo.save(e);
		
		return e;
	}
	public void delete(Long id) {
		Employee e=employeeRepo.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Employee Not Found"));
		employeeRepo.delete(e);
		
	}
}
