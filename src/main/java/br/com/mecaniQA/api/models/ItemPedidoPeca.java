package br.com.mecaniQA.api.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "itens_pedido_peca")
public class ItemPedidoPeca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_pecas_id", nullable = false)
    private PedidoPecas pedidoPecas;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "peca_id", nullable = false)
    private Peca peca;
    @Column(name = "quantidade", nullable = false)
    private int quantidade;

    public ItemPedidoPeca() {
    }

    public ItemPedidoPeca(Long id, PedidoPecas pedidoPecas, Peca peca, int quantidade) {
        this.id = id;
        this.pedidoPecas = pedidoPecas;
        this.peca = peca;
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PedidoPecas getPedidoPecas() {
        return pedidoPecas;
    }

    public void setPedidoPecas(PedidoPecas pedidoPecas) {
        this.pedidoPecas = pedidoPecas;
    }

    public Peca getPeca() {
        return peca;
    }

    public void setPeca(Peca peca) {
        this.peca = peca;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
