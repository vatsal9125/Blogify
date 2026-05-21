package com.vatsal.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vatsal.blog.entities.Comment;

public interface CommentRepo  extends JpaRepository<Comment	, Integer> {

}
