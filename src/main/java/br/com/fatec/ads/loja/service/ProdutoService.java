package br.com.fatec.ads.loja.service;

import br.com.fatec.ads.loja.model.Produto;
import br.com.fatec.ads.loja.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    public ProdutoService(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }
    public Optional<Produto> carregar(Integer id){
        return produtoRepository.findById(id);
    }
    public List<Produto> listar(){
        return produtoRepository.findAll();
    }
    public void salvar(Produto produto) {
        produtoRepository.save(produto);
    }
    public void deletar(Integer id){
        produtoRepository.deleteById(id);
    }
    public Optional<Produto> alterar(Integer id, Produto produto){
        return produtoRepository.findById(id).map(obj-> {
            obj.setKeywords(produto.getKeywords());
            obj.setValor(produto.getValor());
            obj.setNome(produto.getNome());
            obj.setQuantidade(produto.getQuantidade());
            obj.setPromo(produto.getPromo());
            obj.setDescritivo(produto.getDescritivo());
            return produtoRepository.save(obj);
        });
    }

}
