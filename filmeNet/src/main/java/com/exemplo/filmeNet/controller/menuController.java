package com.exemplo.filmeNet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/menus")
public class menuController
{
    @GetMapping("/principal")
    public String carregaMenu()
    {
        return "menus/principal";
    }
}