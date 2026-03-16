package org.example.domain.repository;

import org.example.api.dto.PedidoDTO;
import org.example.domain.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.*;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Busca o histórico de um cliente específico
    List<Pedido> findByClienteIdOrderByCreatedAtDesc(Long clienteId);

    /**
     * QUERY GEOESPACIAL: Busca pedidos em aberto para o leilão,
     * baseando-se na distância entre o móvel e o montador.
     * * ST_DistanceSphere retorna a distância em METROS.
     */
    @Query("SELECT p FROM Pedido p WHERE p.status = 'ABERTO' " +
            "AND p.modoPedido = 'LEILAO' " +
            "AND ST_DistanceSphere(p.localizacao, :localizacaoMontador) <= :raioEmMetros " +
            "ORDER BY p.createdAt DESC")
    List<Pedido> buscarOportunidadesDeLeilao(
            @Param("localizacaoMontador") Point localizacaoMontador,
            @Param("raioEmMetros") double raioEmMetros
    );

    /**
     * QUERY PARA LOJAS B2B: Busca pedidos de preço fixo na região.
     */
    @Query("SELECT p FROM Pedido p WHERE p.status = 'ABERTO' " +
            "AND p.modoPedido = 'LOJA_FIXO' " +
            "AND ST_DistanceSphere(p.localizacao, :localizacaoMontador) <= :raioEmMetros " +
            "ORDER BY p.totalAPagar DESC")
    List<Pedido> buscarOportunidadesDeLojas(
            @Param("localizacaoMontador") Point localizacaoMontador,
            @Param("raioEmMetros") double raioEmMetros
    );

    // O Spring entende que você quer devolver a interface do DTO
// e faz um SELECT apenas nas colunas necessárias!
    @Query("SELECT p.id as id, p.titulo as titulo, p.enderecoTexto as enderecoTexto " +
            "FROM Pedido p WHERE p.status = 'ABERTO'")
    List<PedidoDTO.Response.ResumoFeed> buscarFeedResumido();
}
