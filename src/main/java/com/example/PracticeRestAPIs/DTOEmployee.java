package com.example.PracticeRestAPIs;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.PracticeRestAPIs.enums.*;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
public class DTOEmployee {
	
	  @NotBlank(message = "Title is required")
	    @Size(min = 3, max = 50, message = "Title must be between 3 and 50 characters")
	    private String title;

	    @NotBlank(message = "Description is required")
	    @Size(min = 3, max = 15, message = "Characters should be minimum 3 and maximum 15")
	    private String description;

	    @NotNull(message = "Status is required")
	    private TaskStatus status;

	    @NotNull(message = "Due date is required")
	    @FutureOrPresent(message = "Due date cannot be in the past")
	    private LocalDate dueDate;

	    @NotNull(message = "Priority is required")
	    @Min(value = 1, message = "Priority must be between 1 and 5")
	    @Max(value = 5, message = "Priority must be between 1 and 5")
	    private Integer priority;

	    @NotBlank(message = "Assigned To is required")
	    @Size(min = 3, max = 30, message = "Assigned To must be between 3 and 30 characters")
	    private String assignedTo;

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public TaskStatus getStatus() {
			return status;
		}

		public void setStatus(TaskStatus status) {
			this.status = status;
		}

		public LocalDate getDueDate() {
			return dueDate;
		}

		public void setDueDate(LocalDate dueDate) {
			this.dueDate = dueDate;
		}

		public Integer getPriority() {
			return priority;
		}

		public void setPriority(Integer priority) {
			this.priority = priority;
		}

		public String getAssignedTo() {
			return assignedTo;
		}

		public void setAssignedTo(String assignedTo) {
			this.assignedTo = assignedTo;
		}
	    
	    
}
