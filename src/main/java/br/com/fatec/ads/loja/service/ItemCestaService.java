package br.com.fatec.ads.loja.service;

import br.com.fatec.ads.loja.model.ItemCesta;
import br.com.fatec.ads.loja.model.Produto;
import br.com.fatec.ads.loja.repository.ItemCestaRepository;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class ItemCestaService {
    private final ItemCestaRepository itemCestaRepository;

    public ItemCestaService(ItemCestaRepository itemCestaRepository) {
        this.itemCestaRepository = itemCestaRepository;
    }

    public List<ItemCesta> listar() {
        return itemCestaRepository.findAll();
    }

    public Optional<ItemCesta> carregar(Integer id) {
        return itemCestaRepository.findById(id);
    }

    public void salvar(ItemCesta itemCesta) {
        itemCestaRepository.save(itemCesta);
    }

    public void deletar(Integer id) {
        itemCestaRepository.deleteById(id);
    }

    public Optional<ItemCesta> alterar(Integer id, ItemCesta itemCesta) {
        return itemCestaRepository.findById(id).map(obj -> {
            obj.setQuantidade(itemCesta.getQuantidade());
            obj.setValor(itemCesta.getValor());
            obj.setProduto(itemCesta.getProduto());
            return itemCestaRepository.save(obj);
        });
    }
}
