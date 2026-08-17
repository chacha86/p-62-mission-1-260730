package com.choi.sbb_2_try;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    // Root
    @GetMapping("/")
    public String root(){
        return "redirect:/question/list";
    }
}
