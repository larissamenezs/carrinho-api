package br.com.larissa.carrinho_api.controller;

import br.com.larissa.carrinho_api.dto.ItemRequest;
import br.com.larissa.carrinho_api.model.CarrinhoItem;
import br.com.larissa.carrinho_api.model.Produto;
import br.com.larissa.carrinho_api.service.Carrinho;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/carrinho")
public class CarrinhoController {

    private final Carrinho carrinho;

    public CarrinhoController(Carrinho carrinho) {
        this.carrinho = carrinho;
    }

    @PostMapping("/adicionar")
    public void adicionar(@RequestBody ItemRequest request) {
        carrinho.adicionarProduto(request.getProduto(), request.getQuantidade());
    }

    @GetMapping
    public List<CarrinhoItem> listar() {
        return carrinho.getItensComoLista();
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        carrinho.removerProdutoPorId(id);
    }

    @GetMapping("/total")
    public Double total() {
        return carrinho.calcularTotal();
    }

    @GetMapping("/desconto")
    public Double totalComDesconto(@RequestParam double porcentagem) {
        return carrinho.calcularTotalComDesconto(porcentagem);
    }

    @DeleteMapping("/limpar")
    public void limpar() {
        carrinho.limparCarrinho();
    }

}
