package com.choi.sbb_2_try.question.controller;

import com.choi.sbb_2_try.answer.AnswerForm;
import com.choi.sbb_2_try.question.QuestionForm;
import com.choi.sbb_2_try.question.entity.Question;
import com.choi.sbb_2_try.question.repository.QuestionRepository;
import com.choi.sbb_2_try.question.service.QuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/question")    // URL Prefix
@RequiredArgsConstructor
@Controller
public class QuestionController {

    private final QuestionService questionService;

    // 질문 목록 조회 페이지
    @GetMapping("/list")
    public String list(Model model){
        List<Question> questionList = this.questionService.getList();
        model.addAttribute("questionList", questionList);

        return "question_list";
    }

    // 질문 상세 페이지
    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable Integer id, AnswerForm answerForm){
        Question question = this.questionService.getQuestion(id);
        model.addAttribute("question", question);
        return "question_detail";
    }

    // 질문 생성 페이지 (작성용)
    @GetMapping("/create")
    public String questionCreate(QuestionForm questionForm) {
        return "question_form";
    }

    // 질문 생성 페이지 (등록용)
    @PostMapping("/create")
    public String questionCreate(@Valid QuestionForm questionForm, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "question_form";
        }

        this.questionService.create(questionForm.getSubject(), questionForm.getContent());
        return "redirect:/question/list";
    }
}
