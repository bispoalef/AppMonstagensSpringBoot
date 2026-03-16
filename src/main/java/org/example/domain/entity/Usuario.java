package org.example.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;


import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Data
@EqualsAndHashCode(of = "id")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_completo", nullable = false, length = 150)
    private String nomeCompleto;

    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @Column(name = "senha_hash")
    private String senhaHash;

    @Column(name = "google_id", unique = true)
    private String googleId;

    @Column(name = "cpf_cnpj", length = 20)
    private String cpfCnpj;

    @Column(length = 20)
    private String telefone;

    @Column(name = "tipo_perfil", length = 20)
    private String tipoPerfil; // CLIENTE, MONTADOR, LOJA

    @Column(name = "is_ativo")
    private Boolean isAtivo = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}