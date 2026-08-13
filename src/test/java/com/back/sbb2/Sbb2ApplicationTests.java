package com.back.sbb2;

import com.back.sbb2.question.Question;
import com.back.sbb2.question.QuestionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class Sbb2ApplicationTests {

    @Autowired
    private QuestionRepository questionRepository;

    @Test
    void testJpa1() {
        Question q1 = new Question();
        q1.setSubject("sbb가 무엇인가요?");
        q1.setContent("sbb에 대해서 알고 싶습니다.");
        q1.setCreateDate(LocalDateTime.now());
        this.questionRepository.save(q1);

        Question q2 = new Question();
        q2.setSubject("스프링부트 모델 질문입니다.");
        q2.setContent("id는 자동으로 생성되나요?");
        q2.setCreateDate(LocalDateTime.now());
        this.questionRepository.save(q2);
    }

    void testJpa2() {
        List<Question> all = this.questionRepository.findAll();
        assertEquals(2, all.size());

        Question q1 = all.get(0);
        assertEquals("sbb가 무엇인가요?", q1.getSubject());
    }

    void testJpa3() {
        Optional<Question> oq1 = this.questionRepository.findById(1);
        if(oq1.isPresent()) {
            Question q1 = oq1.get();
            assertEquals("sbb가 무엇인가요?", q1.getSubject());
        }
    }

    void testJpa4() {
        Question q1 = this.questionRepository.findBySubject("sbb가 무엇인가요?");
        assertEquals(1, q1.getId());
    }

    void testJpa5() {
        Question q1 = this.questionRepository.findBySubjectAndContent("sbb가 무엇인가요?", "sbb에 대해서 알고 싶습니다.");
        assertEquals(1, q1.getId());
    }

}
