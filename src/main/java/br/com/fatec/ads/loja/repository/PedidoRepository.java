package br.com.fatec.ads.loja.repository;

import br.com.fatec.ads.loja.model.ItemCesta;
import br.com.fatec.ads.loja.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}
