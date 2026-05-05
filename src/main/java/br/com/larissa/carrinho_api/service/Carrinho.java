package br.com.larissa.carrinho_api.service;

import br.com.larissa.carrinho_api.model.CarrinhoItem;
import br.com.larissa.carrinho_api.model.Produto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Carrinho {

    private HashMap<Produto, Integer> itens = new HashMap<>();

    public Carrinho() {
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        if (itens.containsKey(produto)) {
            int quantidadeAtual = itens.get(produto);
            itens.put(produto, quantidadeAtual + quantidade);
        } else {
            itens.put(produto, quantidade);
        }
    }

    public void removerProdutoPorId(Long id) {
        Produto produtoParaRemover = null;

        for (Produto produto : itens.keySet()) {
            if (java.util.Objects.equals(produto.getId(), id)) {
                produtoParaRemover = produto;
                break;
            }
        }

        if (produtoParaRemover != null) {
            itens.remove(produtoParaRemover);
        }
    }

    public Double calcularTotal() {
        double total = 0.0;

        for (Map.Entry<Produto, Integer> entry : itens.entrySet()) {
            Produto produto = entry.getKey();
            Integer quantidade = entry.getValue();

            total += produto.getPreco() * quantidade;
        }

        return total;
    }

    public Double calcularTotalComDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 100) {
            throw new IllegalArgumentException("Porcentagem inválida");
        }

        double total = calcularTotal();
        double desconto = total * (porcentagem / 100);

        return total - desconto;
    }

    public void limparCarrinho() {
        itens.clear();
    }

    // Método para API retornar os dados
    public Map<Produto, Integer> getItens() {
        return itens;
    }

    public List<CarrinhoItem> getItensComoLista() {
        List<CarrinhoItem> lista = new ArrayList<>();

        for (Produto produto : itens.keySet()) {
            lista.add(new CarrinhoItem(produto, itens.get(produto)));
        }

        return lista;
    }
}