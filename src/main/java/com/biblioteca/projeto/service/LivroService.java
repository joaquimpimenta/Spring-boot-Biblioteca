package com.biblioteca.projeto.service;

import com.biblioteca.projeto.model.Livro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.biblioteca.projeto.repository.LivroRepository;

//camada de serviços onde fica a lógica do sistema
@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public void salvarLivro(Livro livro){

        if(livro.getTitulo().isEmpty()){
            throw new RuntimeException("Está vazio.");
        }

        livroRepository.save(livro);
    }

}
