package org.example.api.dto;

import jakarta.validation.Valid;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public enum PedidoDTO {;

    // --- CONTRATOS DE VALIDAÇÃO ---
    protected interface Titulo {
        @NotBlank @Size(max = 150)
        String getTitulo();
    }

    protected interface Descricao {
        String getDescricao();
    }

    protected interface TotalAPagar {
        @NotNull @Positive(message = "O valor deve ser maior que zero")
        BigDecimal getTotalAPagar();
    }

    protected interface EnderecoTexto {
        @NotBlank @Size(max = 255)
        String getEnderecoTexto();
    }

    protected interface MedidasTexto {
        @Size(max = 100)
        String getMedidasTexto();
    }

    protected interface EspacoConfirmado {
        @NotNull(message = "É obrigatório confirmar o espaço")
        Boolean getEspacoConfirmado();
    }

    protected interface Coordenadas {
        @NotNull Double getLatitude();
        @NotNull Double getLongitude();
    }

    // --- REQUESTS (Entrada de Dados) ---
    public enum Request {;

        @Data
        private static class Base implements Titulo, Descricao, EnderecoTexto, MedidasTexto, EspacoConfirmado, Coordenadas {
            private String titulo;
            private String descricao;
            private String enderecoTexto;
            private String medidasTexto;
            private Boolean espacoConfirmado;
            private Double latitude;
            private Double longitude;
        }

        // Criado pelo Cliente (PF) - O valor será decidido no leilão
        @Data
        @EqualsAndHashCode(callSuper = true)
        public static class NovoLeilao extends Base {}

        // Criado pela Loja (PJ) - Exige que a loja informe o valor que quer pagar
        @Data
        @EqualsAndHashCode(callSuper = true)
        public static class NovaLojaFixo extends Base implements TotalAPagar {
            private BigDecimal totalAPagar;
        }
    }

    public enum Response {;

        // Usado na lista rápida ("Oportunidades") do Montador
        public interface ResumoFeed {
            Long getId();
            String getTitulo();
            String getEnderecoTexto();
            BigDecimal getTotalAPagar();
            String getModoPedido();
            LocalDateTime getCreatedAt();
            // A distância não vem do banco diretamente na entidade,
            // será calculada no Service e retornada em um DTO wrapper, se necessário.
        }

        // Usado quando o usuário clica para ver os detalhes completos
        public interface DetalheCompleto {
            Long getId();
            String getTitulo();
            String getDescricao();
            String getStatus();
            String getEnderecoTexto();
            String getMedidasTexto();
            BigDecimal getTotalAPagar();
        }
    }
}