package br.com.cetits.biblioteca.controller;

import br.com.cetits.biblioteca.model.Livro;
import br.com.cetits.biblioteca.repository.LivroRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroAPIController {

    private final LivroRepository repository;

    public LivroAPIController(LivroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Livro> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Livro salvar(@RequestBody Livro livro) {
        return repository.save(livro);
    }
}
