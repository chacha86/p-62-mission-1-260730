package com.back.preportspboot260807.answer;

import org.springframework.data.jpa.repository.JpaRepository;

//jpa가 제공하는 인터페이스의 하나로 데이터관리작업을 처리하게 해줌
public interface AnswerRepository extends JpaRepository<Answer, Integer> {

}