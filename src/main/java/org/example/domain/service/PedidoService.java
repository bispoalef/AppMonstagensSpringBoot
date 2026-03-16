package org.example.domain.service;

import org.example.api.dto.PedidoDTO;

public interface PedidoService {

    Long criarPedidoLoja(Long lojaId, PedidoDTO.Request.NovaLojaFixo novaLojaFixo);

    Long criarPedidoLeilao(Long clienteId, PedidoDTO.Request.NovoLeilao novoLeilao);
}