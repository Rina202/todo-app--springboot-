package com.to_do_app.toDoApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.to_do_app.toDoApp.entity.Task;
import com.to_do_app.toDoApp.entity.User;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
         List<Task>  findByUser (User u);
}
