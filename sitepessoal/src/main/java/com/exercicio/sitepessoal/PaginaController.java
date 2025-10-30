package com.exercicio.sitepessoal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class PaginaController {
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("nome", "Aluno Spring Boot");
        model.addAttribute("curso", "Ciência da Computação");
        model.addAttribute("descricao", "Aluno Universitário que precisa para de procrastinar seus projetos pessoais.");
        return "index"; /* busca index.html em src/main/resources/templates */
    }
}
