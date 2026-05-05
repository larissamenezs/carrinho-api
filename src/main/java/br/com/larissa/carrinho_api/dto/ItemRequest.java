package br.com.larissa.carrinho_api.dto;

import br.com.larissa.carrinho_api.model.Produto;

public class ItemRequest {

    private Produto produto;
    private int quantidade;

    public ItemRequest() {

    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}