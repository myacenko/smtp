package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Control{

    @GetMapping("test")

    public String get(Model model){

        model.addAttribute("key", "<button>Привет</button>");
        return  "index";
    }

}