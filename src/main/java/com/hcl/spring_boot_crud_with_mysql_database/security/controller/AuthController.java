package com.hcl.spring_boot_crud_with_mysql_database.security.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.spring_boot_crud_with_mysql_database.security.dto.UserRequest;
import com.hcl.spring_boot_crud_with_mysql_database.security.entity.User;
import com.hcl.spring_boot_crud_with_mysql_database.security.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {	
	
	private AuthenticationManager authenticationManager;
	
	private PasswordEncoder passwordEncoder;
	
	private UserService userService;
	
	public AuthController(AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder,
			UserService userService) {
		super();
		this.authenticationManager = authenticationManager;
		this.passwordEncoder = passwordEncoder;
		this.userService = userService;
	}

	@PostMapping("/saveUser")
	public User saveUserController(@RequestBody User user) {
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userService.saveUserService(user);
	}

	@PostMapping("/login")
	public ResponseEntity<?> loginUserController(@RequestBody UserRequest userRequest){
		
		Authentication authentication =authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
				userRequest.getUsername(), userRequest.getPassword()));
		
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
        return ResponseEntity.ok("Login successful");
	}
	
}
