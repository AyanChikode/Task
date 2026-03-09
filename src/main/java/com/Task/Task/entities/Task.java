package com.Task.Task.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name="tasks")
public class Task {
	
	public enum TaskStatus{
		 
		PENDING,
		COMPLETED,
		INPROGRESS
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private LocalDate TaskDate;
	private LocalTime TaskTime;
	private String Duration;
	private String Subject;
	private String TaskDetails;
	private TaskStatus TaskStatus;

	@ManyToOne
	@JoinColumn(name=("userId"))
	@JsonIgnoreProperties(value="userid", allowSetters = true)
	private User userid;
}
