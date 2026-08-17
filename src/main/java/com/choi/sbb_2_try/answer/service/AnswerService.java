package com.choi.sbb_2_try.answer.service;

import com.choi.sbb_2_try.answer.entity.Answer;
import com.choi.sbb_2_try.answer.repository.AnswerRepository;
import com.choi.sbb_2_try.question.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class AnswerService {

    private final AnswerRepository answerRepository;


    // 답변 생성
    public void create (Question question, String content){
        Answer answer = new Answer();

        answer.setContent(content);
        answer.setCreateDate(LocalDateTime.now());
        answer.setQuestion(question);

        this.answerRepository.save(answer);
    }
}
