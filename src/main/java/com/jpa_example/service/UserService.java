package com.jpa_example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jpa_example.model.User;
import com.jpa_example.repository.UserRepository;

import jakarta.transaction.Transactional;

/*
@Transactional : Spring에서 트랜잭션을 관리하기위한 어노테이션임

- ex -
예를 들어 UserService에 이런 코드들이 있다고 해보자.
userRepository.save(user);
sendWelcomeEmail(user);
updateStatus();

중간에 하나라도 실패하면 첫 번째 userRepository.save(user) 하기 전으로 롤백 된다.

01. @Transactional 어노테이션을 클래스 위에 붙이면 UserService에서 만든 모든 public 메서드가
    트랜잭션 처리된다.
02. @Transactional 어노테이션을 메서드 위에 붙이면 해당 메서드만 트랜잭션 처리된다.
03. JPA는 원래 "EntityManager" 객체를 통해 DB를 다룬다.
    트랜잭션이 없으면 DB에 반영(commit) 되지 않는다.
    sava() 호출을 해도 트랜잭션이 있어야 DB에 반영된다는 것

04. 읽기 작업만 하는 경우 @Transactional(readOnly = true)로 성능 최적화 할 수 있음.

05. @Transactional 로 롤백되는 것은 런타임 에러(언체크 예외)만 해당된다.
    체크예외는 기본적으로 롤백에 해당되지 않는데
    @Transactional(rollbackFor = Exception.class)로 설정하면 체크예외도 롤백됨.
 */
@Service
@Transactional
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	/* INSERT : 회원가입, String 으로 하나씩 받는 로직
	public User registerUser(String userId, String userName, String password, String email) {
		User user = new User(userId, userName, password, email);
		
		return userRepository.save(user);
	}
	*/
	
	/* INSERT : 회원가입, Entity 로 받는 로직 */
	public User registerUser(User user) {
		return userRepository.save(user);
	}
	
}
