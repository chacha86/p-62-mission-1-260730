package com.back.preportspboot260807.question;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//jpa가 제공하는 인터페이스의 하나로 데이터관리작업을 처리하게 해줌
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    Question findBySubject(String subject);
    Question findBySubjectAndContent(String subject, String content);
    List<Question> findBySubjectLike(String subject);
}