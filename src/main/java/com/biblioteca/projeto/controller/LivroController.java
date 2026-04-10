package com.biblioteca.projeto.controller;

import com.biblioteca.projeto.model.Livro;
import com.biblioteca.projeto.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/livro")
public class LivroController {

    @Autowired
    private LivroService service;

    @PostMapping
    public void inserir(@RequestBody Livro livro){
        service.salvarLivro(livro);
    }

}
