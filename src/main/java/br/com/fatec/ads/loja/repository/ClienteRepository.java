package br.com.fatec.ads.loja.repository;

import br.com.fatec.ads.loja.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
