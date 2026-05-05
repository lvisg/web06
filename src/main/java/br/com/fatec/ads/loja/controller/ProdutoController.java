package br.com.fatec.ads.loja.controller;

import br.com.fatec.ads.loja.model.Produto;
import br.com.fatec.ads.loja.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produto")
public class ProdutoController {
    private final ProdutoService produtoService;
    public ProdutoController(ProdutoService produtoService){
        this.produtoService=produtoService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Produto> carregar(@PathVariable Integer id){
        return produtoService.carregar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/vitrine")
    public ResponseEntity<List<Produto>> retornaVitrine(){
        return ResponseEntity.ok(produtoService.listar());
    }
    @PostMapping
    public ResponseEntity<Produto> gravar(@RequestBody Produto novo){
        produtoService.salvar(novo);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Produto> alterar(@PathVariable Integer id,@RequestBody Produto produto){
        return produtoService.alterar(id, produto).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleta(@PathVariable Integer id) {
        if(produtoService.carregar(id).isPresent()){
            produtoService.deletar(id);
            return ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.notFound().build();
        }
    }
}
