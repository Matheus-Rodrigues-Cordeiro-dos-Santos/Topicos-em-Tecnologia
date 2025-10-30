package com.atividade1.projeto1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {
    @GetMapping("/")
    public String Hello(Model model){
        model.addAttribute("nome", "Matheus");
        return "index";
    }
}
