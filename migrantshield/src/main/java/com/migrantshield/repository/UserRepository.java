package com.migrantshield.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.migrantshield.entity.User;

public interface UserRepository extends JpaRepository<User, Long>  {
	User findByUsernameAndPasswordAndRole(String username, String password, String role);
    User findByUsername(String username);
}
