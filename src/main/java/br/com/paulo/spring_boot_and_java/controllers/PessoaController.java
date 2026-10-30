package br.com.paulo.spring_boot_and_java.controllers;

import br.com.paulo.spring_boot_and_java.model.Pessoa;
import br.com.paulo.spring_boot_and_java.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService pessoaService;

    @RequestMapping(method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Pessoa> consultarTodos() {
        return pessoaService.consultarTodos();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa consultarPorId(@PathVariable("id") Long id) {
        return pessoaService.consultarPorId(id);
    }

    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa cadastrar(@RequestBody Pessoa pessoa) {
        return pessoaService.cadastrar(pessoa);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa atualizar(@RequestBody Pessoa pessoa,  @PathVariable("id") Long id) {
        pessoa.setId(id);
        return pessoaService.atualizar(pessoa);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deletar(@PathVariable("id") Long id) {
        pessoaService.deletar(id);
    }
}
