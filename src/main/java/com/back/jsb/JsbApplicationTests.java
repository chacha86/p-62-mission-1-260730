package com.back.jsb;

import com.back.jsb.post.question.entity.Question;
import com.back.jsb.post.question.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import java.time.LocalDateTime;

//@Profile("test")
@Configuration
@RequiredArgsConstructor
public class JsbApplicationTests {

    @Autowired
    @Lazy
    private JsbApplicationTests self;
    private final QuestionRepository questionRepository;

    @Bean
    ApplicationRunner initDataRunner() {
        return args -> {

            if(this.questionRepository.count() > 0) {
                return;
            }

            Question q1 = new Question();
            q1.setSubject("sbb가 무엇인가요?");
            q1.setContent("sbb에 대해서 알고 싶습니다.");
            q1.setCreateDate(LocalDateTime.now());
            this.questionRepository.save(q1);  // 첫번째 질문 저장

            Question q2 = new Question();
            q2.setSubject("스프링부트 모델 질문입니다.");
            q2.setContent("id는 자동으로 생성되나요?");
            q2.setCreateDate(LocalDateTime.now());
            this.questionRepository.save(q2);  // 두번째 질문 저장
        };
    }
}
