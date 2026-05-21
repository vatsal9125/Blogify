package com.vatsal.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vatsal.blog.entities.Role;

public interface RoleRepo  extends JpaRepository<Role, Integer>{

}
