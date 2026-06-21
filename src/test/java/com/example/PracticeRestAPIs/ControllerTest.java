package com.example.PracticeRestAPIs;
import static org.mockito.ArgumentMatchers.any;
import java.time.LocalDate;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import com.example.PracticeRestAPIs.Exceptions.ResourceNotFoundException;
import com.example.PracticeRestAPIs.enums.TaskStatus;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.http.MediaType;
@WebMvcTest(StudentController.class)
public class ControllerTest {
	@Autowired
	private MockMvc mockMvc;
	@MockitoBean
	private ServiceHe service;
	@Test
	public void saveSuccessTest() throws Exception{
		 String taskJson = """
			        {
			            "title":"Learn Spring Boot",
			            "description":"Practice JPA",
			            "status":"TODO",
			            "dueDate":"2026-07-01",
			            "priority":3,
			            "assignedTo":"Mahesh"
			        }
			        """;

		 DTOEmployee dto = new DTOEmployee();

		    dto.setTitle("Learn Spring Boot");
		    dto.setDescription("Practice JPA");
		    dto.setStatus(TaskStatus.TODO);
		    dto.setDueDate(LocalDate.of(2026,7,1));
		    dto.setPriority(3);
		    dto.setAssignedTo("Mahesh");


		    when(service.save(any(DTOEmployee.class)))
		            .thenReturn(dto);
			    mockMvc.perform(post("/tasks")
			            .contentType(MediaType.APPLICATION_JSON)
			            .content(taskJson))
			            .andExpect(status().isCreated())
			            .andExpect(jsonPath("$.title").value("Learn Spring Boot"));
			    
		
	}
	@Test
	public void saveFailTest() throws Exception{
		 String taskJson = """
			        {
			            "title":"Learn Spring Boot",
			            "description":"Practice JPA",
			            "status":"TODO",
			            "dueDate":"2026-06-01",
			            "priority":3,
			            "assignedTo":"Mahesh"
			        }
			        """;

		 	
			    mockMvc.perform(post("/tasks")
			            .contentType(MediaType.APPLICATION_JSON)
			            .content(taskJson))
			            .andExpect(status().isBadRequest())
			            .andExpect(jsonPath("$.status").value(400));
			    
		
	}
	@Test
	public void getTaskSucessTest() throws Exception {
		when(service.getEmployee(1L)).thenReturn(new Employee());
		mockMvc.perform(get("/tasks")
				.param("id","1"))
		.andExpect(status().isOk());
	}
	@Test
	public void getTaskFailTest() throws Exception {
		when(service.getEmployee(1L)).thenThrow(new ResourceNotFoundException("Employee Not Found"));
		mockMvc.perform(get("/tasks")
				.param("id","1"))
		.andExpect(status().isNotFound())
		.andExpect(content().string("Employee Not Found"));
	}
	@Test
	public void deleteTest() throws Exception {
		doNothing().when(service).delete(1L);;
		mockMvc.perform(delete("/tasks/1"))
		.andExpect(status().isNoContent());
		
	}
	@Test
	public void deleteFailTest() throws Exception {
		doThrow(new ResourceNotFoundException("Employee Not Found") ).when(service).delete(1L);;
		mockMvc.perform(delete("/tasks/1"))
		.andExpect(status().isNotFound());
		
	}
	
}
