package br.com.cetits.biblioteca.controller;

import br.com.cetits.biblioteca.model.Livro;
import br.com.cetits.biblioteca.repository.LivroRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    // LISTAR LIVROS
    @GetMapping
    public String listar(Model model) {

        model.addAttribute("livros", repository.findAll());

        return "livros";
    }

    // ABRIR FORMULÁRIO
    @GetMapping("/novo")
    public String novoLivro(Model model) {

        model.addAttribute("livro", new Livro());

        return "formulario";
    }

    // SALVAR LIVRO
    @PostMapping
    public String salvar(@ModelAttribute Livro livro) {

        repository.save(livro);

        return "redirect:/livros";
    }
}