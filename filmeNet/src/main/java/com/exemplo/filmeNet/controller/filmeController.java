package com.exemplo.filmeNet.controller;

import com.exemplo.filmeNet.model.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/filmes")
public class filmeController
{
    @Autowired
    private FilmeRepository repository;
    @Autowired
    private GeneroRepository repositoryGenero;

    @GetMapping("/formulario")
    public String carregaFormulario(Long id, Model model )
    {
        if(id != null)
        {
            Filme f1 = repository.getReferenceById(id);
            model.addAttribute("filme",f1);
        }
        model.addAttribute("listaGenero", repositoryGenero.findAll());
        return "/filmes/formulario";
    }

    @PostMapping("/formulario")
    public String cadastraFilme(DadosCadastroFilme dados)
    {
        Filme F1= new Filme(dados);
        repository.save(F1);
        return "/filmes/formulario";
    }

    @GetMapping("/listagem")
    public String carregaListagem(Model model)
    {
        model.addAttribute("lista",repository.findAll());
        return "/filmes/listagem";
    }

    @DeleteMapping
    @Transactional
    public String removeFilme(Long id) {
        repository.deleteById(id);
        return "redirect:/filmes/listagem";
    }

    @PutMapping("/formulario")
    @Transactional
    public String alteraFilme(DadosAlteracaoFilme dados)
    {
        Filme f1 = repository.getReferenceById(dados.id());
        f1.atualizaDados(dados);
        return "redirect:/filmes/formulario";
    }


}