package com.jpa_example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.jpa_example.model.User;
import com.jpa_example.model.dto.UserDTO;
import com.jpa_example.service.UserService;

@Controller
public class IndexController {

	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String signinForm() {
		return "signin";
	}
	
	@PostMapping("/users/create")
	public String usersCreate(UserDTO userDto) {
		// form data를 DTO로 받아서 엔티티로 변환 : toEntity() 로직은 DTO 객체에 있음
		User user = userDto.toEntity();
		
		// Entity로 변환해서 userService의 회원가입 메서드 호출
		userService.registerUser(user);
		
		return "redirect:/";
	}
	
}
