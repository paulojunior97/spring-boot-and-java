package br.com.paulo.spring_boot_and_java.service;

import br.com.paulo.spring_boot_and_java.exception.UnsupportedMathOperationException;
import br.com.paulo.spring_boot_and_java.model.Pessoa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PessoaService {

    private final AtomicLong counter = new AtomicLong();

    public Pessoa consultarPorId(Long id) {
        return getPessoas()
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new UnsupportedMathOperationException(
                        "Não foi possivel localizar pessoa por ID"
                ));
    }

    public List<Pessoa> consultarTodos() {
        return getPessoas();
    }

    public Pessoa cadastrar(Pessoa pessoa){
        return pessoa;
    }

    public Pessoa atualizar(Pessoa pessoa){
        return pessoa;
    }

    public void deletar(Long id){}

    private List<Pessoa> getPessoas(){
        var resultado = new ArrayList<Pessoa>();
        for (var i = 0; i < 10; i++) {
            resultado.add(new Pessoa(
                    counter.incrementAndGet()
                    , "Teste".concat(String.valueOf(i))
                    , "teste".concat(String.valueOf(i)).concat("@email.com")
                    , "Endereco completo".concat(String.valueOf(i))
            ));
        }
        return  resultado;
    }
}
