package com.jpa_example.model.dto;

import com.jpa_example.model.User;

import lombok.Data;

@Data
public class UserDTO {

	private String userId;
	private String userName;
	private String password;
	private String email;
	
	public User toEntity() {
		return new User(userId, userName, password, email);
	}
	
}
