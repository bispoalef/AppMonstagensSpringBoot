package org.example.domain.service;

import lombok.RequiredArgsConstructor;
import org.example.api.dto.PedidoDTO;
import org.example.configuration.exception.ExceptionPersonalizada;
import org.example.domain.entity.Pedido;
import org.example.domain.entity.Usuario;
import org.example.domain.repository.PedidoRepository;
import org.example.domain.repository.UsuarioRepository;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor // Lombok injeta os repositórios automaticamente
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final GeometryFactory geometryFactory; // Injetado via bean de configuração

    @Transactional
    public Long criarPedidoLeilao(Long clienteId, PedidoDTO.Request.NovoLeilao dto) {

        Usuario cliente = usuarioRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        // 1. Converte Lat/Lng para o Point do PostGIS (SRID 4326 é o padrão GPS)
        Point localizacao = geometryFactory.createPoint(new Coordinate(dto.getLongitude(), dto.getLatitude()));
        localizacao.setSRID(4326);

        // 2. Monta a Entidade usando o Builder do Lombok
        Pedido novoPedido = Pedido.builder()
                .cliente(cliente)
                .titulo(dto.getTitulo())
                .descricao(dto.getDescricao())
                .enderecoTexto(dto.getEnderecoTexto())
                .medidasTexto(dto.getMedidasTexto())
                .espacoConfirmado(dto.getEspacoConfirmado())
                .localizacao(localizacao)
                .modoPedido("LEILAO")
                .status("ABERTO")
                // O totalAPagar será definido depois, quando o leilão acabar
                .build();

        // 3. Salva no banco e retorna apenas o ID
        var pedidoSalvo = pedidoRepository.save(novoPedido);
        return pedidoSalvo.getId();
    }

    @Transactional
    public Long criarPedidoLoja(Long lojaId, PedidoDTO.Request.NovaLojaFixo dto) {

        Usuario loja = usuarioRepository.findById(lojaId)
                .orElseThrow(() -> new ExceptionPersonalizada("Loja com ID " + lojaId + " não encontrada"));

        Point localizacao = geometryFactory.createPoint(new Coordinate(dto.getLongitude(), dto.getLatitude()));
        localizacao.setSRID(4326);

        Pedido novoPedido = Pedido.builder()
                .cliente(loja)
                .titulo(dto.getTitulo())
                .descricao(dto.getDescricao())
                .enderecoTexto(dto.getEnderecoTexto())
                .localizacao(localizacao)
                .modoPedido("LOJA_FIXO")
                .status("ABERTO")
                .totalAPagar(dto.getTotalAPagar()) // A loja já define o valor de face
                .build();

        var pedidoSalvo = pedidoRepository.save(novoPedido);
        return pedidoSalvo.getId();
    }
}