package com.abhay.blogapp.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhay.blogapp.entities.Comment;
import com.abhay.blogapp.entities.Post;
import com.abhay.blogapp.entities.User;
import com.abhay.blogapp.exceptions.ResourceNotFoundException;
import com.abhay.blogapp.payloads.CommentDto;
import com.abhay.blogapp.repositories.CommentRepo;
import com.abhay.blogapp.repositories.PostRepo;
import com.abhay.blogapp.repositories.UserRepo;
import com.abhay.blogapp.services.CommentService;
@Service
public class CommentServiceImpl implements CommentService {
	
	@Autowired
	private PostRepo postRepo;
	@Autowired
	private UserRepo userRepo;
	@Autowired
	private CommentRepo commentRepo;

	@Autowired
	private ModelMapper modelMapper;
	@Override
	public CommentDto createComment(CommentDto commentDto, Integer postId, Integer userId) {
		Post post = postRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post", "postId", postId));
		User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "userId", userId));
		Comment comment = modelMapper.map(commentDto, Comment.class);
		comment.setPost(post);
		comment.setUser(user);
		Comment savedComment = commentRepo.save(comment);
		return modelMapper.map(savedComment, CommentDto.class);
		
	}

	@Override
	public void deleteComment(Integer commentId) {
		// Implementation logic to delete a comment
		Comment comment = commentRepo.findById(commentId)
				.orElseThrow(() -> new ResourceNotFoundException("Comment", "commentId", commentId));
		commentRepo.delete(comment);
		
	}
	

}
