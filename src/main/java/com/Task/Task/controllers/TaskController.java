package com.Task.Task.controllers;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task.Task.dtos.Taskdto;
import com.Task.Task.dtos.Userdto;
import com.Task.Task.entities.Task;
import com.Task.Task.entities.User;
import com.Task.Task.services.Taskservice;
import com.Task.Task.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/task")
@CrossOrigin
public class TaskController {
	
	@Autowired
	private Taskservice taskservice;
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	
	public ResponseEntity<Task> saveTaskInTable (@Valid @RequestBody Taskdto taskdto){
		Task task = new Task();
		task.setDuration(taskdto.getDuration());
		task.setSubject(taskdto.getSubject());
		task.setTaskDate(LocalDate.now());
		task.setTaskDetails(taskdto.getTaskDetails());
		task.setTaskTime(LocalTime.now());
		task.setTaskStatus(taskdto.getTaskStatus());

//		User user = userService.getUserById(taskdto.getUserid());
//		task.setUserid(user);
		
		Task saveTask = taskservice.saveTask(task);
		
		return new ResponseEntity<>(saveTask, HttpStatus.CREATED);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Task>> getallUserInTable(){
		List<Task> tasks = taskservice.getAllTask();
		
		if( tasks == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(tasks, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	
	public ResponseEntity<Task>getUserById(@PathVariable ("id") int id){
		Task task = taskservice.getTaskById(id);
		
		if(task == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(task, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void>deleteTaskById(@PathVariable ("id") int id){
		Task task = taskservice.getTaskById(id);
		
		if(task == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		taskservice.deleteTaskById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Task>updateTaskById( @PathVariable ("id") int id ,@Valid @RequestBody Taskdto taskdto ){
		Task task = taskservice.getTaskById(id);
		
		if(task == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		task.setDuration(taskdto.getDuration());
		task.setSubject(taskdto.getSubject());
		task.setTaskDate(LocalDate.now());
		task.setTaskDetails(taskdto.getTaskDetails());
		task.setTaskTime(LocalTime.now());
		task.setTaskStatus(taskdto.getTaskStatus());
		
//		User user = userService.getUserById(taskdto.getUserid());
//		task.setUserid(user);
		
		Task saveTask = taskservice.saveTask(task);
		
		return new ResponseEntity<>(saveTask, HttpStatus.CREATED);
	}
		
	
}
