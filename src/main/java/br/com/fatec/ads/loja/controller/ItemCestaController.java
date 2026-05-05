package br.com.fatec.ads.loja.controller;

import br.com.fatec.ads.loja.model.ItemCesta;
import br.com.fatec.ads.loja.model.Produto;
import br.com.fatec.ads.loja.service.ItemCestaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itemcesta")
public class ItemCestaController {
    private final ItemCestaService itemCestaService;

    public ItemCestaController(ItemCestaService itemCestaService) {
        this.itemCestaService = itemCestaService;
    }

    @GetMapping
    public ResponseEntity<List<ItemCesta>> listar() {
        return ResponseEntity.ok(itemCestaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemCesta> carregar(@PathVariable Integer id) {
        return itemCestaService.carregar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ItemCesta> salvar(@RequestBody ItemCesta itemCesta) {
        itemCestaService.salvar(itemCesta);
        return ResponseEntity.status(HttpStatus.CREATED).body(itemCesta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemCesta> alterar(@PathVariable Integer id, @RequestBody ItemCesta itemCesta) {
        return itemCestaService.alterar(id, itemCesta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        if (itemCestaService.carregar(id).isPresent()) {
            itemCestaService.deletar(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}