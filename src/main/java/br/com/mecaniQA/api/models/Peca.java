package br.com.mecaniQA.api.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pecas")
public class Peca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;
    @Column(name = "codigo_de_barras", nullable = false, length = 50)
    private String codigoDeBarras;
    @Column(name = "fornecedor", nullable = false, length = 100)
    private String fornecedor;
    @Column(name = "qtd_estoque", nullable = false)
    private int qtdEstoque;
    @Column(name = "preco_custo", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private double precoCusto;
    @Column(name = "preco_venda", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private double precoVenda;
    @Column(name = "data_cadastro", nullable = false)
    private LocalDateTime dataCadastro;
    @Column(name = "data_ultima_atualizacao")
    private LocalDateTime dataUltimaAtualizacao;
    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_peca", nullable = false, length = 50)
    private CategoriaPeca categoriaPeca;
    @Column(name = "cor", length = 50)
    private String cor;
    @Column(name = "tamanho", length = 50)
    private String tamanho;

    public Peca() {
    }

    @PrePersist
    protected void definirDataCadastro() {
        if (dataCadastro == null) {
            dataCadastro = LocalDateTime.now();
        }
    }

    @PreUpdate
    protected void definirDataUltimaAtualizacao() {
        dataUltimaAtualizacao = LocalDateTime.now();
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public void setQtdEstoque(int qtdEstoque) {
        this.qtdEstoque = qtdEstoque;
    }

    public void setPrecoCusto(double precoCusto) {
        this.precoCusto = precoCusto;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public void setCategoriaPeca(CategoriaPeca categoriaPeca) {
        this.categoriaPeca = categoriaPeca;
    }

    public void setCodigoDeBarras(String codigoDeBarras) {this.codigoDeBarras = codigoDeBarras;}

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigoDeBarras() {
        return codigoDeBarras;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public double getPrecoCusto() {
        return precoCusto;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public LocalDateTime getDataUltimaAtualizacao() {
        return dataUltimaAtualizacao;
    }

    public CategoriaPeca getCategoriaPeca() {
        return categoriaPeca;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public void setDataUltimaAtualizacao(LocalDateTime dataUltimaAtualizacao) {
        this.dataUltimaAtualizacao = dataUltimaAtualizacao;
    }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public String getTamanho() { return tamanho; }
    public void setTamanho(String tamanho) { this.tamanho = tamanho; }

    public Peca(Long id, String nome, String codigoDeBarras, String fornecedor, double precoVenda, double precoCusto, CategoriaPeca categoriaPeca) {
        this.id = id;
        this.nome = nome;
        this.codigoDeBarras = codigoDeBarras;
        this.fornecedor = fornecedor;
        this.precoVenda = precoVenda;
        this.precoCusto = precoCusto;
        this.categoriaPeca = categoriaPeca;
    }
}
