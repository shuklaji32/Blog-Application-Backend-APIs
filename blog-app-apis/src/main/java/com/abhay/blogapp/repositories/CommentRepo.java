package com.abhay.blogapp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhay.blogapp.entities.Comment;

public interface CommentRepo extends JpaRepository<Comment, Integer> {

	// Custom query methods can be defined here if needed
	// For example, to find comments by post or user, you can add methods like:
	// List<Comment> findByPost(Post post);
	// List<Comment> findByUser(User user);

}
