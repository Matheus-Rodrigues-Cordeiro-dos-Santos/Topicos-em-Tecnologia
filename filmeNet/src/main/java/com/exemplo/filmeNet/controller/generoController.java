package com.exemplo.filmeNet.controller;

import com.exemplo.filmeNet.model.DadosCadastroGenero;
import com.exemplo.filmeNet.model.Genero;
import com.exemplo.filmeNet.model.GeneroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/generos")
public class generoController
{
    @Autowired
    private GeneroRepository repository;

    @GetMapping("/formulario")
    public String carregaFormulario()
    {
        return "generos/formulario";
    }

    @PostMapping("/formulario")
    public String cadastraGenero(DadosCadastroGenero dados)
    {
        Genero g1 = new Genero(dados);
        repository.save(g1);
        return "generos/formulario";
    }
    @GetMapping("/listagem")
    public String carregaListagemGenero(Model model)
    {
        model.addAttribute("lista",repository.findAll());
        return "generos/listagem";
    }

}