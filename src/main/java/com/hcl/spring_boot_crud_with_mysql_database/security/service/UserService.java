package com.hcl.spring_boot_crud_with_mysql_database.security.service;

import org.springframework.stereotype.Service;

import com.hcl.spring_boot_crud_with_mysql_database.security.entity.User;
import com.hcl.spring_boot_crud_with_mysql_database.security.repository.RoleRepository;
import com.hcl.spring_boot_crud_with_mysql_database.security.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;
	
	private final RoleRepository roleRepository;
	
	public UserService(UserRepository userRepository, RoleRepository roleRepository) {
		super();
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
	}
	
	public User saveUserService(User user) {
		return userRepository.save(user);
	}
	
	public User findUserByNameService(String username) {
		return userRepository.findByUsername(username).orElse(null);
		
	}
	
}
