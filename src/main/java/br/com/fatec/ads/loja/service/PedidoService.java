package br.com.fatec.ads.loja.service;

import br.com.fatec.ads.loja.model.Cliente;
import br.com.fatec.ads.loja.model.ItemCesta;
import br.com.fatec.ads.loja.model.Pedido;
import br.com.fatec.ads.loja.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> carregar(Integer id) {
        return pedidoRepository.findById(id);
    }

    public void deletar(Integer id) {
        pedidoRepository.deleteById(id);
    }

    public void salvar(Pedido pedido) {
        pedidoRepository.save(pedido);
    }

    public Optional<Pedido> alterar(Integer id, Pedido pedido) {
        return pedidoRepository.findById(id).map(obj -> {
            obj.setValor(pedido.getValor());
            obj.setItens(pedido.getItens());
            obj.setMetodoPagamento(pedido.getMetodoPagamento());
            obj.setStatus(pedido.getStatus());
            obj.setCliente(pedido.getCliente());
            return pedidoRepository.save(obj);
        });
    }
}
