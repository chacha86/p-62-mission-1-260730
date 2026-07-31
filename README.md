# 【BE14 점프 투 스프링부트 2장 과제 제출용】

## 실습 범위

* **2-01 ~ 2-16** 까지.

## 구현 클래스

### Answer 관련 (com.mysite.sbb.answer)

* **`Answer.java`**: 질문에 대한 답변을 나타내는 엔티티 클래스.
* **`AnswerController.java`**: 답변 관련 요청을 처리하는 컨트롤러 클래스.
* **`AnswerService.java`**: 답변 관련 비즈니스 로직을 처리하는 서비스 클래스.
* **`AnswerRepository.java`**: 답변 관련 데이터베이스 접근을 처리하는 레포 인터페이스.
* **`AnswerForm.java`**: 답변의 Valid를 확인하는 폼 클래스.

### Question 관련 (com.mysite.sbb.question)

* **`Question.java`**: 질문을 나타내는 엔티티 클래스.
* **`QuestionController.java`**: 질문 관련 요청을 처리하는 컨트롤러 클래스.
* **`QuestionService.java`**: 질문 관련 비즈니스 로직을 처리하는 서비스 클래스.
* **`QuestionRepository.java`**: 질문 관련 데이터베이스 접근을 처리하는 레포 인터페이스.
* **`QuestionForm.java`**: 질문의 Valid를 확인하는 폼 클래스.

### 그 외 (com.mysite.sbb)

* **`MainController.java`**: 컨트롤러 구현 실습을 위해 만들어 본 더미 클래스.
* **`DataNotFoundException.java`**: 데이터가 없는 경우 예외 클래스.
* **`SbbAppRunner.java`**: 앱 구동 관련 클래스 실습용.

## 구현 HTML

* **question_form.html**: 질문 작성 폼을 구현한 HTML 파일.
* **question_list.html**: 질문 목록을 구현한 HTML 파일.
* **question_detail.html**: 질문 상세 페이지를 구현한 HTML 파일.
* **layout.html**: 공통 레이아웃을 구현한 HTML 파일.
* **form_errors.html**: 폼 에러를 구현한 HTML 파일.
