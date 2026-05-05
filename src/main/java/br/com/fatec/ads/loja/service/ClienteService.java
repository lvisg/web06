package br.com.fatec.ads.loja.service;

import br.com.fatec.ads.loja.model.Cliente;
import br.com.fatec.ads.loja.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> carregar(Integer id) {
        return clienteRepository.findById(id);
    }

    public void salvar(Cliente cliente) {
        clienteRepository.save(cliente);
    }

    public void deletar(Integer id) {
        clienteRepository.deleteById(id);
    }

    public Optional<Cliente> alterar(Integer id, Cliente cliente) {
        return clienteRepository.findById(id).map(obj -> {
            obj.setCodigo(cliente.getCodigo());
            obj.setNome(cliente.getNome());
            obj.setCpf(cliente.getCpf());
            obj.setCep(cliente.getCep());
            obj.setEmail(cliente.getEmail());
            obj.setMunicipio(cliente.getMunicipio());
            obj.setNumero(cliente.getNumero());
            obj.setRua(cliente.getRua());
            obj.setUf(cliente.getUf());
            obj.setTelefone(cliente.getTelefone());
            return clienteRepository.save(obj);
        });
    }
}
