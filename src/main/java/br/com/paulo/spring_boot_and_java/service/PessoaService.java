package br.com.paulo.spring_boot_and_java.service;

import br.com.paulo.spring_boot_and_java.data.dto.PessoaDTO;
import br.com.paulo.spring_boot_and_java.exception.ResourceNotFoundException;
import br.com.paulo.spring_boot_and_java.model.Pessoa;
import br.com.paulo.spring_boot_and_java.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import static br.com.paulo.spring_boot_and_java.mapper.ObjectMapper.parseListObjects;
import static br.com.paulo.spring_boot_and_java.mapper.ObjectMapper.parseObject;

@Service
public class PessoaService {

    private final AtomicLong counter = new AtomicLong();

    @Autowired
    private PessoaRepository repository;

    public PessoaDTO consultarPorId(Long id) {
        return parseObject(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Não foi possivel localizar pessoa por ID"
                )), PessoaDTO.class);
    }

    public List<PessoaDTO> consultarTodos() {
        return parseListObjects(repository.findAll(), PessoaDTO.class);
    }

    public PessoaDTO cadastrar(PessoaDTO pessoa){
        return parseObject(repository.save(parseObject(pessoa, Pessoa.class)), PessoaDTO.class);
    }

    public PessoaDTO atualizar(PessoaDTO pessoa){
        consultarPorId(pessoa.getId());
        return parseObject(repository.save(parseObject(pessoa, Pessoa.class)), PessoaDTO.class);
    }

    public void deletar(Long id){
        repository.delete(parseObject(consultarPorId(id), Pessoa.class));
    }
}
