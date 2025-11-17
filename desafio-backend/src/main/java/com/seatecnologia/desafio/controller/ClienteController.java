package com.seatecnologia.desafio.controller;

import com.seatecnologia.desafio.model.Cliente;
import com.seatecnologia.desafio.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // GET - Listar todos os clientes
    @GetMapping
    public ResponseEntity<List<Cliente>> listarTodos() {
        List<Cliente> clientes = clienteService.findAll();
        return ResponseEntity.ok(clientes);
    }

    // GET - Buscar cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteService.findById(id);
        return cliente.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // GET - Buscar cliente por CPF
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<Cliente> buscarPorCpf(@PathVariable String cpf) {
        Optional<Cliente> cliente = clienteService.findByCpf(cpf);
        return cliente.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // POST - Criar novo cliente
    @PostMapping
    public ResponseEntity<Cliente> criar(@RequestBody Cliente cliente) {
        try {
            // 1. Verificar se CPF já existe
            if (clienteService.existsByCpf(cliente.getCpf())) {
                // Se o CPF já existe, retorna um Bad Request
                return ResponseEntity.badRequest().body(null); 
            }
            
            // 2. Tenta salvar o cliente
            Cliente clienteSalvo = clienteService.save(cliente);
            return ResponseEntity.ok(clienteSalvo);
        } catch (Exception e) {
            // **IMPORTANTE PARA O DEBUGGING:** Imprime o erro no console
            e.printStackTrace(); 
            
            // Retorna 400 Bad Request para o cliente da API
            return ResponseEntity.badRequest().body(null);
        }
    }

    // PUT - Atualizar cliente existente
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        try {
            // Verificar se cliente existe
            if (!clienteService.findById(id).isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            // Verificar se CPF já existe em outro cliente
            Optional<Cliente> clienteComCpf = clienteService.findByCpf(cliente.getCpf());
            if (clienteComCpf.isPresent() && !clienteComCpf.get().getId().equals(id)) {
                return ResponseEntity.badRequest().body(null);
            }
            
            cliente.setId(id); // Garantir que o ID seja o mesmo
            Cliente clienteAtualizado = clienteService.save(cliente);
            return ResponseEntity.ok(clienteAtualizado);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(null);
        }
    }

    // DELETE - Deletar cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            if (!clienteService.findById(id).isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            clienteService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(null);
        }
    }
}