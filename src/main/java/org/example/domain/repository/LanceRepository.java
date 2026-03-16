package org.example.domain.repository;

import org.example.domain.entity.Lance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LanceRepository extends JpaRepository<Lance, Long> {

    // Busca todos os lances de um pedido específico, ordenados pelo valor mais barato
    List<Lance> findByPedidoIdOrderByValorOfertaAsc(Long pedidoId);

    // Verifica se um montador já deu lance neste pedido para evitar spam
    boolean existsByPedidoIdAndMontadorId(Long pedidoId, Long montadorId);
}