package org.example.domain.repository;

import org.example.domain.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Essencial para o login convencional
    Optional<Usuario> findByEmail(String email);

    // Essencial para o login via Google
    Optional<Usuario> findByGoogleId(String googleId);

    // Verifica se um CPF/CNPJ já existe
    boolean existsByCpfCnpj(String cpfCnpj);
}