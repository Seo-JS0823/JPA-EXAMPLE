package com.jpa_example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/*
01. 실제 테이블과 1 : 1 매핑
02. 시퀀스 사용 시 generatedValue(generetor = "") 주의
03. 필요한 것 : 디폴트 생성자
              : Getter 와 Setter
              : 전체 생성자 (있으면 편함)
04. @Column(name = "") 실제 테이블의 컬럼명 매핑

주의할 점
User Entity 필드에서 userId 필드는 I가 대문자죠?
HTML 폼 태그 내부에서
<input type="text" name="userid"> : 매핑 실패
<input type="text" name="userId"> : 매핑 성공
뭐 이런게 다있어?

대소문자 정확하게 필드랑 똑같이 해야되는.
 */
@Entity
@Table(name = "USERS")	// User Entity와 매핑되는 실제 테이블 이름
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "users_seq_gen")	// generator 는 JPA가 인식하는 시퀀스 별칭 느낌
	@SequenceGenerator(
		name = "users_seq_gen",			// JPA에서 사용할 generator 이름
		sequenceName = "USERS_SEQ",		// 오라클에서 만든 시퀀스 이름
		allocationSize = 1				// 오라클 시퀀스 INCREMENT 와 맞춰주기
	)
	@Column(name = "SEQ")
	private Long seq;
	
	@Column(name = "USERID", nullable = false, unique = true, length = 20)
	private String userId;
	
	@Column(name = "USERNAME", nullable = false, length = 20)
	private String userName;
	
	@Column(name = "PASSWORD", nullable = false, length = 64)
	private String password;
	
	@Column(name = "EMAIL", unique = true, length = 355)
	private String email;
	
	/*
	JPA에서 (디폴트 생성자)는 꼭 필요하다.
	new User()로 생성하지 않고 Java의 리플렉션 기술을 사용해 인스턴스를 생성하기 때문이다.
	리플렉션은 private 접근제어자도 접근가능해서 protected 여도 상관없음.
	접근제어자가 protected인 이유는 엔티티는 보통 비즈니스 로직에서 "항상 의미 있는 값들을 가진 상태"로 생성되는 게 바람직하다고 함.
	 */
	protected User() {}
	
	/* 전체 필드 생성자 */
	public User(String userId, String userName, String password, String email) {
		this.userId = userId;
		this.userName = userName;
		this.password = password;
		this.email = email;
	}
	
	/* Getter & Setter */
	public Long getSeq() { return seq; }	// 시퀀스 자동 생성이라 setter 없음
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}













