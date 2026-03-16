package org.example.domain.repository;

import org.example.domain.entity.PerfilMontador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerfilMontadorRepository extends JpaRepository<PerfilMontador, Long> {

    // Busca o perfil completo atrelado a um usuário
    Optional<PerfilMontador> findByUsuarioId(Long usuarioId);
}