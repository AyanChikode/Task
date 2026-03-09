package com.Task.Task.servicesIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Task.entities.Task;
import com.Task.Task.repositories.TaskRepository;
import com.Task.Task.services.Taskservice;

@Service
public class TaskIMPL implements Taskservice {

	@Autowired
	private TaskRepository taskRepository;
	@Override
	public Task saveTask(Task task) {
		// TODO Auto-generated method stub
		return taskRepository.save(task);
	}

	@Override
	public List<Task> getAllTask() {
		// TODO Auto-generated method stub
		return taskRepository.findAll();
	}

	@Override
	public Task getTaskById(int id) {
		// TODO Auto-generated method stub
		return taskRepository.findById(id).orElse(null);
	}

	@Override
	public void deleteTaskById(int id) {
		// TODO Auto-generated method stub
		taskRepository.deleteById(id);
	}

}
