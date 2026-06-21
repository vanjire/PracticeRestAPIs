package com.example.PracticeRestAPIs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.PracticeRestAPIs.enums.TaskStatus;

import jakarta.validation.Valid;

@Controller
public class StudentController {
	@Autowired
	private ServiceHe service;
	@PostMapping("/tasks")
	@ResponseBody
	public ResponseEntity<DTOEmployee> saveTask(@Valid @RequestBody DTOEmployee e) {
		
		
		return  ResponseEntity
				.status(201)
				.body(service.save(e));
	}
	@GetMapping("/tasks")
	@ResponseBody
public ResponseEntity<?> getTask(@RequestParam Long id){
		return ResponseEntity.ok(service.getEmployee(id));
	}
	@PutMapping("/tasks")
	@ResponseBody
	public ResponseEntity<?> updateTask(@RequestParam Long id,@RequestParam TaskStatus status) {
		return ResponseEntity.ok(service.update(id, status));
	}
	@DeleteMapping("/tasks/{id}")
	@ResponseBody
	public ResponseEntity<Void>  delete(@PathVariable Long id){
		service.delete(id);
		return ResponseEntity
				.status(HttpStatus.NO_CONTENT)
				.build();
				
	}
	
}
