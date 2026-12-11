package br.com.paulo.spring_boot_and_java.controllers;

import br.com.paulo.spring_boot_and_java.data.dto.PessoaDTO;
import br.com.paulo.spring_boot_and_java.model.Pessoa;
import br.com.paulo.spring_boot_and_java.service.PessoaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private static final Logger logger = LoggerFactory.getLogger(PessoaController.class);
    @Autowired
    private PessoaService pessoaService;

    @RequestMapping(method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PessoaDTO> consultarTodos() {
        logger.info("Consultando todas as pessoas usando log INFO");
        logger.debug("Consultando todas as pessoas usando log DEBUG");
        logger.warn("Consultando todas as pessoas usando log WARN");
        logger.error("Consultando todas as pessoas usando log ERROR");
        return pessoaService.consultarTodos();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public PessoaDTO consultarPorId(@PathVariable("id") Long id) {
        return pessoaService.consultarPorId(id);
    }

    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    public PessoaDTO cadastrar(@RequestBody PessoaDTO pessoa) {
        return pessoaService.cadastrar(pessoa);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public PessoaDTO atualizar(@RequestBody PessoaDTO pessoa,  @PathVariable("id") Long id) {
        pessoa.setId(id);
        return pessoaService.atualizar(pessoa);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deletar(@PathVariable("id") Long id) {
        pessoaService.deletar(id);
    }
}
