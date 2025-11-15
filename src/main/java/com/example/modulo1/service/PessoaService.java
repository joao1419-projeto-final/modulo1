package com.example.modulo1.service;

import com.example.modulo1.model.Pessoa;
import com.example.modulo1.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public Pessoa criar(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    public Page<Pessoa> listar(Pageable pageable) {
        return pessoaRepository.findByAtivoTrue(pageable);
    }

    public Optional<Pessoa> buscarPorId(Long id) {
        return pessoaRepository.findById(id);
    }

    public Pessoa atualizar(Long id, Pessoa pessoaAtualizada) {
        return pessoaRepository.findById(id).map(p -> {
            p.setNome(pessoaAtualizada.getNome());
            p.setDtNascimento(pessoaAtualizada.getDtNascimento());
            p.setAtivo(pessoaAtualizada.getAtivo());
            return pessoaRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

    public void deletar(Long id) {
        pessoaRepository.deleteById(id);
    }
}
