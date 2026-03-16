package org.example.api.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.api.dto.PedidoDTO;
import org.example.domain.entity.Pedido;
import org.example.domain.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "v1/pedidos", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "pedidos", description = "APIs de Pedidos")
@RequiredArgsConstructor
@Validated
public class PedidoController {

    private final PedidoService pedidoService;

    // TODO: Obter o ID do usuário logado via token JWT do Spring Security
    // Por enquanto, simulamos recebendo pelo Header para testar no Postman

    @PostMapping("/leilao")
    public ResponseEntity<Long> criarNovoLeilao(
            @RequestHeader("X-Usuario-Id") Long clienteId,
            @Valid @RequestBody PedidoDTO.Request.NovoLeilao request) {

        Pedido pedidoSalvo = pedidoService.criarPedidoLeilao(clienteId, request);

        // Retornamos 201 Created e o ID do pedido gerado
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoSalvo.getId());
    }

    @PostMapping("/loja")
    public ResponseEntity<Long> criarNovaOfertaLoja(
            @RequestHeader("X-Usuario-Id") Long lojaId,
            @Valid @RequestBody PedidoDTO.Request.NovaLojaFixo request) {

        Pedido pedidoSalvo = pedidoService.criarPedidoLoja(lojaId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoSalvo.getId());
    }

    // --- Endpoints de Listagem (Para o App) ---

    @GetMapping("/feed/montador")
    public ResponseEntity<?> listarOportunidadesParaMontador(
            @RequestHeader("X-Usuario-Id") Long montadorId,
            @RequestParam Double latAtual,
            @RequestParam Double lngAtual) {

        // Aqui você chamará o service que usa aquela query PostGIS com o raio
        // pedidoService.buscarFeedOportunidades(montadorId, latAtual, lngAtual);

        return ResponseEntity.ok("Endpoint em construção...");
    }
}