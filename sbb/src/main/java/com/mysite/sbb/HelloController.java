package com.mysite.sbb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
    @GetMapping("/hello")
    @ResponseBody
    public String hello(){
        //return "Hello World"; // 1-03
        //return "Hello SBB "; // 1-04
        return "Hello Spring Boot Board";
    }
}
