package com.jpa_example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa_example.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	/*
	save(S entity)		: INSERT 또는 UPDATE
	findById(ID id)		: PK로 한 건 조회
	findAll()			: 모든 엔티티 조회
	deleteById(ID id)	: PK로 한 건 삭제
	delete(S entity)	: 엔티티로 삭제
	existsById(ID id)	: 존재 여부 체크
	count()				: 전체 개수
	
	위 메서드들은 작성하지 않아도 JpaRepository를 상속하면 기본적으로 사용 가능함 (extends)
	 */
}
