package com.example.PracticeRestAPIs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.util.Optional;
@ExtendWith(MockitoExtension.class)
public class serviceTest {
	@Mock
	EmployeeRepo employeeRepo;
	@InjectMocks
	ServiceHe service;
	@Test
	public void getEmployeeTest() {
		when(employeeRepo.findById(1L)).thenReturn(Optional.of(new  Employee()));
		Employee e=service.getEmployee(1L);
		assertNotNull(e);
	}
}
