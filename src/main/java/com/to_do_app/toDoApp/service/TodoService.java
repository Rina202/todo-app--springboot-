package com.to_do_app.toDoApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.to_do_app.toDoApp.entity.Task;
import com.to_do_app.toDoApp.entity.User;
import com.to_do_app.toDoApp.repo.TaskRepository;
import com.to_do_app.toDoApp.repo.UserRepository;

@Service
public class TodoService {
	
	private final UserRepository userRepo;
	private final TaskRepository taskRepo;
	
	public TodoService(UserRepository userRepo, TaskRepository taskRepo) {
		super();
		this.userRepo = userRepo;
		this.taskRepo = taskRepo;
	}
	
	public User registerUser (User u) {
		return userRepo.save(u);
	}

	public User getUser(String uname) {
		return userRepo.findByUsername(uname);
	}
	
	 // Task
    public Task addTask(Task t) {
        return taskRepo.save(t);
    }

    public List<Task> getTasksByUser(User usertsk) {
        return taskRepo.findByUser(usertsk);
    }

    public void deleteTask(Long id) {
        taskRepo.deleteById(id);
    }
	
}
