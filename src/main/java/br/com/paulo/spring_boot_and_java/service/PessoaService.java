package br.com.paulo.spring_boot_and_java.service;

import br.com.paulo.spring_boot_and_java.exception.ResourceNotFoundException;
import br.com.paulo.spring_boot_and_java.exception.UnsupportedMathOperationException;
import br.com.paulo.spring_boot_and_java.model.Pessoa;
import br.com.paulo.spring_boot_and_java.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PessoaService {

    private final AtomicLong counter = new AtomicLong();

    @Autowired
    private PessoaRepository repository;

    public Pessoa consultarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Não foi possivel localizar pessoa por ID"
                ));
    }

    public List<Pessoa> consultarTodos() {
        return repository.findAll();
    }

    public Pessoa cadastrar(Pessoa pessoa){
        return repository.save(pessoa);
    }

    public Pessoa atualizar(Pessoa pessoa){
        consultarPorId(pessoa.getId());
        return repository.save(pessoa);
    }

    public void deletar(Long id){
        repository.delete(consultarPorId(id));
    }
}
