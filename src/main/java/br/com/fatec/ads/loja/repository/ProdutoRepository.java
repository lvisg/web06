package br.com.fatec.ads.loja.repository;

import br.com.fatec.ads.loja.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository <Produto, Integer> {
}
