package br.com.mecaniQA.api.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.PrePersist;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedido_pecas")
public class PedidoPecas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "fornecedor", nullable = false, length = 100)
    private String fornecedor;
    @Column(name = "data_pedido", nullable = false)
    private LocalDateTime dataPedido;
    @Column(name = "data_previsao")
    private LocalDateTime dataPrevisao;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private StatusPedidoPeca status;
    @Column(name = "valor_total", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private double valorTotal;
    @Column(name = "forma_pagamento", length = 20)
    private String formaPagamento;
    @Column(name = "observacoes", columnDefinition = "TEXT")
    private String observacoes;
    @OneToMany(mappedBy = "pedidoPecas", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedidoPeca> itens;

    public PedidoPecas() {
        this.itens = new ArrayList<>();
    }

    @PrePersist
    protected void definirDataPedido() {
        if (dataPedido == null) {
            dataPedido = LocalDateTime.now();
        }
    }

    public PedidoPecas(Long id, LocalDateTime dataPedido, LocalDateTime dataPrevisao, StatusPedidoPeca status,
                       double valorTotal, String formaPagamento, String observacoes) {
        this.id = id;
        this.dataPedido = dataPedido;
        this.dataPrevisao = dataPrevisao;
        this.status = status;
        this.valorTotal = valorTotal;
        this.formaPagamento = formaPagamento;
        this.observacoes = observacoes;
        this.itens = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFornecedor() { return fornecedor; }
    public void setFornecedor(String fornecedor) { this.fornecedor = fornecedor; }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }

    public LocalDateTime getDataPrevisao() {
        return dataPrevisao;
    }

    public void setDataPrevisao(LocalDateTime dataPrevisao) {
        this.dataPrevisao = dataPrevisao;
    }

    public StatusPedidoPeca getStatus() {
        return status;
    }

    public void setStatus(StatusPedidoPeca status) {
        this.status = status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public List<ItemPedidoPeca> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoPeca> itens) {
        this.itens = itens;
    }
}
