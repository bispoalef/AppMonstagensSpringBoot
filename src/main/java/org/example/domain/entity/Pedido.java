package org.example.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.locationtech.jts.geom.Point;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pedidos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    @ToString.Exclude // Evita loop no log
    private Usuario cliente;

    @Column(length = 150)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "modo_pedido", length = 20)
    private String modoPedido; // LEILAO, LOJA_FIXO

    @Column(length = 30)
    private String status; // ABERTO, AGUARDANDO_PAGAMENTO, EM_EXECUCAO...

    @Column(name = "total_a_pagar")
    private BigDecimal totalAPagar;

    // O tipo Point do JTS lidará com o PostGIS perfeitamente
    @Column(columnDefinition = "geometry(Point,4326)")
    private Point localizacao;

    @Column(name = "endereco_texto")
    private String enderecoTexto;

    @Column(name = "medidas_texto", length = 100)
    private String medidasTexto;

    @Column(name = "espaco_confirmado")
    private Boolean espacoConfirmado;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Lance> lances;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}