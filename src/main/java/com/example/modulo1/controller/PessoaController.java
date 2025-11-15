package com.example.modulo1.controller;

import com.example.modulo1.model.Pessoa;
import com.example.modulo1.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService pessoaService;

    @PostMapping
    public Pessoa criarPessoa(@RequestBody Pessoa pessoa) {
        return pessoaService.criar(pessoa);
    }

    @GetMapping
    public Page<Pessoa> listarPessoas(@RequestParam(defaultValue = "0") int page) {
        return pessoaService.listar(PageRequest.of(page, 10));
    }

    @GetMapping("/{id}")
    public Pessoa buscarPessoa(@PathVariable Long id) {
        return pessoaService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

    @PutMapping("/{id}")
    public Pessoa atualizarPessoa(@PathVariable Long id, @RequestBody Pessoa pessoa) {
        return pessoaService.atualizar(id, pessoa);
    }

    @DeleteMapping("/{id}")
    public void deletarPessoa(@PathVariable Long id) {
        pessoaService.deletar(id);
    }
}
