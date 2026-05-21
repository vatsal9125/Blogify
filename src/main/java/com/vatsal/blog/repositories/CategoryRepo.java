package com.vatsal.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vatsal.blog.entities.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

}
