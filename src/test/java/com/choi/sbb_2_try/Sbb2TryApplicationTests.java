package com.choi.sbb_2_try;

import com.choi.sbb_2_try.answer.entity.Answer;
import com.choi.sbb_2_try.answer.repository.AnswerRepository;
import com.choi.sbb_2_try.question.entity.Question;
import com.choi.sbb_2_try.question.repository.QuestionRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
class Sbb2TryApplicationTests {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Test
    @Transactional
    void testJpa(){
        Optional<Question> oq = this.questionRepository.findById(2);
        assertTrue(oq.isPresent());
        Question question = oq.get();

        List<Answer> a = question.getAnswerList();

        assertEquals(1, a.size());
        assertEquals("네 자동으로 생성됩니다.", a.get(0).getContent());

    }

}
