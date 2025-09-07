package com.abhay.blogapp.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
	private int id;
	@NotEmpty
	@Size(min=4,message="UserName must be minimum of 4 character")
	private String name;
	@Email(message = "Email is not valid")
	private String email;
	@NotEmpty
	@Size(min=3,max=15,message = "Password must be min of 3 char and max of 15 char")
	private String password;
	@NotEmpty
	private String about;
}
