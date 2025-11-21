package com.example.frasesscren.controller;

import com.example.frasesscren.Frase;
import com.example.frasesscren.service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FraseController {

    @Autowired
    private FraseService servico;

    @GetMapping("/series/frases")
     public FraseDTO obterFraseAleatoria(){
        return servico.obterFraseAleatoria();
    }





}
