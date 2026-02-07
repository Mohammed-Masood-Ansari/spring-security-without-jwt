package com.hcl.spring_boot_crud_with_mysql_database.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.spring_boot_crud_with_mysql_database.security.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	Optional<User> findByUsername(String username);
}
