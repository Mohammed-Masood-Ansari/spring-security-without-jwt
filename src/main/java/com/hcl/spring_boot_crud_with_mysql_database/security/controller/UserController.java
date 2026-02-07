package com.hcl.spring_boot_crud_with_mysql_database.security.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.spring_boot_crud_with_mysql_database.security.entity.User;
import com.hcl.spring_boot_crud_with_mysql_database.security.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;
	
	private final PasswordEncoder passwordEncoder;
	

	public UserController(UserService userService, PasswordEncoder passwordEncoder) {
		super();
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
	}


	
	
	@GetMapping(value = "/getUser/{username}")
	public String getUser(@PathVariable(name = "username") String username) {
		return userService.findUserByNameService(username).getUsername();
	}
	
	@GetMapping("/todayDate")
	public String getTodaysDate() {
		return "06-06-2024";
	}
}
