package com.seatecnologia.desafio.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZÀ-ÿ0-9 ]+$", message = "Nome permite apenas letras, espaços e números")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @NotBlank(message = "CPF é obrigatório")
    @Column(nullable = false, unique = true)
    private String cpf;
    
    @Embedded
    private Endereco endereco;
    
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Telefone> telefones = new ArrayList<>();
    
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EmailContato> emails = new ArrayList<>();
    
    // Construtores
    public Cliente() {}
    
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    
    public List<Telefone> getTelefones() { return telefones; }
    public void setTelefones(List<Telefone> telefones) { this.telefones = telefones; }
    
    public List<EmailContato> getEmails() { return emails; }
    public void setEmails(List<EmailContato> emails) { this.emails = emails; }
    
    // Métodos auxiliares para adicionar telefones e emails
    public void adicionarTelefone(Telefone telefone) {
        telefone.setCliente(this);
        this.telefones.add(telefone);
    }
    
    public void adicionarEmail(EmailContato email) {
        email.setCliente(this);
        this.emails.add(email);
    }
    
    public void removerTelefone(Telefone telefone) {
        telefones.remove(telefone);
        telefone.setCliente(null);
    }
    
    public void removerEmail(EmailContato email) {
        emails.remove(email);
        email.setCliente(null);
    }
}