package com.example.modulo1.service;

import com.example.modulo1.model.Pessoa;
import com.example.modulo1.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public Pessoa criar(Pessoa pessoa) {
        pessoa.setAtivo(true); // garante ativo ao criar
        return pessoaRepository.save(pessoa);
    }

    public Page<Pessoa> listar(Pageable pageable) {
        return pessoaRepository.findByAtivoTrue(pageable);
    }

    public Pessoa buscarPorId(Long id) {
        return pessoaRepository.findById(id)
                .filter(Pessoa::getAtivo) // só retorna ativos
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada ou inativa"));
    }

    public Pessoa atualizar(Long id, Pessoa pessoaAtualizada) {
        return pessoaRepository.findById(id)
                .filter(Pessoa::getAtivo)
                .map(p -> {
                    p.setNome(pessoaAtualizada.getNome());
                    p.setDtNascimento(pessoaAtualizada.getDtNascimento());
                    return pessoaRepository.save(p);
                })
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada ou inativa"));
    }

    public void deletar(Long id) {
        pessoaRepository.findById(id)
                .filter(Pessoa::getAtivo)
                .map(p -> {
                    p.setAtivo(false); // soft delete
                    return pessoaRepository.save(p);
                })
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada ou inativa"));
    }
}
