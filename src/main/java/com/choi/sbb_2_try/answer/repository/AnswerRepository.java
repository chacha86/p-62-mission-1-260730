package com.choi.sbb_2_try.answer.repository;

import com.choi.sbb_2_try.answer.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer,Integer> {
}
