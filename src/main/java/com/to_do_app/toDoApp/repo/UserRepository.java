package com.to_do_app.toDoApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.to_do_app.toDoApp.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
     User findByUsername(String username);
}
