package com.filmestore.model;

/**
 * Representa um produto (um filme digital) vendido na loja.
 * Nada aqui depende de banco de dados — os dados vêm de um CSV.
 */
public class Produto {

    // ID do produto, vindo do CSV
    private String id;

    // Nome/título do filme
    private String titulo;

    // Descrição do filme
    private String descricao;

    // Preço do filme
    private double preco;

    // Construtor vazio (necessário para JSON)
    public Produto() {}

    /**
     * Construtor usado quando criamos produtos a partir do CSV.
     */
    public Produto(String id, String titulo, String descricao, double preco) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.preco = preco;
    }

    // Getters e setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
}
