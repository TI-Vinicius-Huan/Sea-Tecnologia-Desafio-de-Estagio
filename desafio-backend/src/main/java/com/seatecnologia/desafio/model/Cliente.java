package com.seatecnologia.desafio.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    
    // Mapeamento de Telefones
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Telefone> telefones = new ArrayList<>();
    
    // Mapeamento de Emails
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
    
    /**
     * CORREÇÃO CRÍTICA: Define o cliente em cada objeto Telefone.
     * Isso garante que a FK 'cliente_id' seja preenchida, resolvendo o erro NULL not allowed.
     */
    public void setTelefones(List<Telefone> telefones) {
        this.telefones.clear();
        if (telefones != null) {
            for (Telefone telefone : telefones) {
                telefone.setCliente(this); // Associa Telefone ao Cliente
                this.telefones.add(telefone);
            }
        }
    }
    
    public List<EmailContato> getEmails() { return emails; }
    
    /**
     * CORREÇÃO CRÍTICA: Define o cliente em cada objeto EmailContato.
     * Isso garante que a FK 'cliente_id' seja preenchida, resolvendo o erro NULL not allowed.
     */
    public void setEmails(List<EmailContato> emails) {
        this.emails.clear();
        if (emails != null) {
            for (EmailContato email : emails) {
                email.setCliente(this); // Associa EmailContato ao Cliente
                this.emails.add(email);
            }
        }
    }
    
    // Métodos auxiliares para adicionar telefones e emails (Mantidos por conveniência)
    
    public void adicionarTelefone(Telefone telefone) {
        if (!this.telefones.contains(telefone)) {
            telefone.setCliente(this);
            this.telefones.add(telefone);
        }
    }
    
    public void adicionarEmail(EmailContato email) {
        if (!this.emails.contains(email)) {
            email.setCliente(this);
            this.emails.add(email);
        }
    }
    
    public void removerTelefone(Telefone telefone) {
        if (this.telefones.remove(telefone)) {
            telefone.setCliente(null);
        }
    }
    
    public void removerEmail(EmailContato email) {
        if (this.emails.remove(email)) {
            email.setCliente(null);
        }
    }

    // Adicionando equals e hashCode baseados no ID (melhor prática para entidades)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}