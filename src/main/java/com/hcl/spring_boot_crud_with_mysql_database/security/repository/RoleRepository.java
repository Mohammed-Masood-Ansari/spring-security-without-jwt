package com.hcl.spring_boot_crud_with_mysql_database.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.spring_boot_crud_with_mysql_database.security.entity.Role;

public interface RoleRepository  extends JpaRepository<Role, Integer>{

}
