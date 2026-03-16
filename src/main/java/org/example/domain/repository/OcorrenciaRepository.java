package org.example.domain.repository;

import org.example.domain.entity.Ocorrencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {

    // Lista todas as avarias ou problemas relatados em um pedido específico
    List<Ocorrencia> findByPedidoId(Long pedidoId);
}