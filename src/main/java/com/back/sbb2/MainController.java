package com.back.sbb2;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MainController {
    @GetMapping("/sbb")
    @ResponseBody
    // @ResponseBody 애너테이션을 생략한다면 스
    // 프링 부트는 'index'라는 문자열을 리턴하는 대신
    // index라는 이름의 템플릿 파일을 찾게 된다.
    // 템플릿 파일에 관한 내용은 2-07절
    public String index() {
        return "안녕하세요 sbb에 오신 것을 환영합니다.";
    }

    @GetMapping
    public String root() {
        return "redirect:/question/list";
    }
}


// spring boot devtools에 의해 서버 재시작하지 않고
// 브라우저만 새로고침하면 문자열이 제대로 출력된다