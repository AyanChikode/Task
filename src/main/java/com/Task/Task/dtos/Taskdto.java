package com.Task.Task.dtos;

import java.time.LocalDate;
import java.time.LocalTime;

import com.Task.Task.entities.Task.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Taskdto {

	@NotBlank(message = "Task Date is Required")
	private LocalDate TaskDate;
	@NotBlank(message = "Task Time is Required")
	private LocalTime TaskTime;
	@NotBlank(message = "Task Duration is Required")
	private String Duration;
	@NotBlank(message = "Task Subject is Required")
	private String Subject;
	@NotBlank(message = "Task TaskDetails is Required")
	private String TaskDetails;
	@NotBlank(message = "Task TaskStatus is Required")
	private TaskStatus TaskStatus;
	
	@NotBlank(message = "User Id is Required")
	private int userid;
}
