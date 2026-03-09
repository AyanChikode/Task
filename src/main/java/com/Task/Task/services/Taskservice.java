package com.Task.Task.services;

import java.util.List;

import com.Task.Task.entities.Task;


public interface Taskservice {

	Task saveTask (Task task);
	
	List<Task> getAllTask();
	
	Task getTaskById (int id);
	
	void deleteTaskById (int id);
}
