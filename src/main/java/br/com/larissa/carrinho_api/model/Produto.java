package br.com.larissa.carrinho_api.model;

import java.util.Objects;

public class Produto {
    private Long id;
    private String nome;
    private Double preco;

    public Produto() {
    }

    public Produto(Long id, String nome, Double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Double getPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Produto)) { //se obj não é um produto
            return false;
        }
        Produto outro = (Produto) obj;

        return Objects.equals(this.id, outro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
