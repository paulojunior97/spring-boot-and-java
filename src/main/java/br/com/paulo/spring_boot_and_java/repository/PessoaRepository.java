package br.com.paulo.spring_boot_and_java.repository;

import br.com.paulo.spring_boot_and_java.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
