package com.abhay.blogapp.payloads;

import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

import com.abhay.blogapp.entities.Category;
import com.abhay.blogapp.entities.Comment;
import com.abhay.blogapp.entities.User;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostDto {
	private Integer Id;
	private String title;	
	private String content;	
	
	  private String imageName; 
	  private Date addedDate; 
	  //private boolean live;
	  private CategoryDto category; 
	  private UserDto user;
	  private Set<CommentDto> comments=new HashSet<>();
	@Override
	public String toString() {
		return "PostDto [title=" + title + ", content=" + content + ", imageName=" + imageName + ", addedDate="
				+ addedDate + ", category=" + category + ", user=" + user + "]";
	}
	 
}
