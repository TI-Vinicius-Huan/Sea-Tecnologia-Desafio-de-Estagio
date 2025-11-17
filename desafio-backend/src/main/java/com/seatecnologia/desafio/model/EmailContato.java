package com.seatecnologia.desafio.model;

import javax.persistence.*;
import javax.validation.constraints.Email;

@Entity
@Table(name = "emails")
public class EmailContato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Email(message = "E-mail deve ser válido")
    @Column(nullable = false)
    private String email;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    
    // Construtores
    public EmailContato() {}
    
    public EmailContato(String email, Cliente cliente) {
        this.email = email;
        this.cliente = cliente;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
}