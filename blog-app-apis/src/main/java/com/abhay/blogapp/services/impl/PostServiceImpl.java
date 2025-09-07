package com.abhay.blogapp.services.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.abhay.blogapp.entities.Category;
import com.abhay.blogapp.entities.Post;
import com.abhay.blogapp.entities.User;
import com.abhay.blogapp.exceptions.ResourceNotFoundException;
import com.abhay.blogapp.payloads.CategoryDto;
import com.abhay.blogapp.payloads.PostDto;
import com.abhay.blogapp.payloads.PostResponse;
import com.abhay.blogapp.repositories.CategoryRepo;
import com.abhay.blogapp.repositories.PostRepo;
import com.abhay.blogapp.repositories.UserRepo;
import com.abhay.blogapp.services.PostService;

@Service
public class PostServiceImpl implements PostService{

	@Autowired
	private PostRepo postRepo;
	
	@Autowired
	private ModelMapper modelmapper;
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private CategoryRepo categoryRepo;

	@Override
	public PostDto createPost(PostDto postDto,Integer userId,Integer categoryId) {
		// TODO Auto-generated method stub
		User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User", "userId", userId));
		Category category=categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "Id", categoryId));
		Post post=this.modelmapper.map(postDto, Post.class);
		post.setImageName("default.png");
		post.setAddedDate(new Date());
		post.setCategory(category);
		post.setUser(user);
		Post newPost=this.postRepo.save(post);
		
		return this.modelmapper.map(newPost, PostDto.class);
	}

	@Override
	public PostDto updatePost(PostDto postDto, Integer postId) {
		// TODO Auto-generated method stub
		Post post=postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post", "postId", postId) );
		post.setTitle(postDto.getTitle());
		post.setContent(postDto.getContent());
		post.setImageName(postDto.getImageName());
		Post updatedPost=postRepo.save(post);	
		//System.out.println(updatedPost);
		return modelmapper.map(updatedPost,PostDto.class);
	}

	@Override
	public void deletePost(Integer postId) {
		// TODO Auto-generated method stub
		Post post=postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post", "postId", postId) );
		postRepo.delete(post);
	}

	@Override
	public PostResponse getAllPost(Integer pageNumber,Integer pageSize,String sortBy,String sortDir) {
		// TODO Auto-generated method stub
		Sort sort=(sortDir.equalsIgnoreCase("asc"))?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
		Pageable p=PageRequest.of(pageNumber, pageSize, sort);
		Page<Post> pagePost=postRepo.findAll(p);
		List<Post> posts=pagePost.getContent();
		List<PostDto>postDtos=new ArrayList<>();
		for(Post post:posts) {
			postDtos.add(modelmapper.map(post, PostDto.class));
		}
		PostResponse postResponse=new PostResponse();
		postResponse.setContent(postDtos);
		postResponse.setPageNumber(pagePost.getNumber());
		postResponse.setPageSize(pagePost.getSize());
		postResponse.setTotalElements(pagePost.getNumberOfElements());
		postResponse.setTotalPages(pagePost.getTotalPages());
		postResponse.setLastPage(pagePost.isLast());
		return postResponse;
	}

	@Override
	public PostDto getPostById(Integer postId) {
		// TODO Auto-generated method stub
		Post post=postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post", "postId", postId) );
		return this.modelmapper.map(post, PostDto.class);
	}

	@Override
	public List<PostDto> getPostByCategory(Integer categoryId) {
		// TODO Auto-generated method stub
		Category category=categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "Id", categoryId));
		List<Post> posts=postRepo.findByCategory(category);
		List<PostDto>postDtos=new ArrayList<>();
		for(Post post:posts) {
			postDtos.add(modelmapper.map(post, PostDto.class));
		}
		//List<PostDto> postDtos=posts.stream().map(post-> modelmapper.map(posts, PostDto.class)).collect(Collectors.toList());
		return postDtos;
	}

	@Override
	public List<PostDto> getPostByUser(Integer userId) {
		// TODO Auto-generated method stub
		User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User", "userId", userId));
		List<Post> posts=postRepo.findByUser(user);
		List<PostDto>postDtos=new ArrayList<>();
		for(Post post:posts) {
			postDtos.add(modelmapper.map(post, PostDto.class));
		}
		//List<PostDto>postDtos=posts.stream().map(post-> modelmapper.map(posts, PostDto.class)).collect(Collectors.toList());
		//System.out.println("In Service"+postDtos);
		return postDtos;
	}

	@Override
	public List<PostDto> searchPostsByTitle(String Keyword) { 
		// TODO Auto-generated method stub
		List<Post> posts=postRepo.findByTitleContaining(Keyword);
		List<PostDto>postDtos=new ArrayList<>();
		for(Post post:posts) {
			postDtos.add(modelmapper.map(post, PostDto.class));
		}
		return postDtos;
	}
	
	

}
