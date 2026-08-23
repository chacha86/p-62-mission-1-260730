package com.back.jsb.post.answer.repository;

import com.back.jsb.post.answer.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Integer> {
}
