package com.abhay.blogapp.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.abhay.blogapp.entities.User;
import com.abhay.blogapp.exceptions.ResourceNotFoundException;
import com.abhay.blogapp.repositories.UserRepo;

@Service
public class CustomUserDetailService implements UserDetailsService {

	@Autowired
	private UserRepo userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = this.userRepository.findByEmail(username)
				.orElseThrow(() -> new ResourceNotFoundException("User", "email", username));
		
		return user;
	}
	/*
	 * private Collection<? extends GrantedAuthority> getAuthorities(Set<Role>
	 * roles) { return roles.stream() .map(role -> new
	 * SimpleGrantedAuthority(role.getName())) .collect(Collectors.toList()); }
	 */

}
