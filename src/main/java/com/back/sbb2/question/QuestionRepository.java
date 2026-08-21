package com.back.sbb2.question;
// 리포지터리 = 데이터베이스 테이블들의 데이터들을 저장, 조회, 수정, 삭제


import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Integer> {
    Question findBySubject(String subject);
    Question findBySubjectAndContent(String subject, String content);
}
