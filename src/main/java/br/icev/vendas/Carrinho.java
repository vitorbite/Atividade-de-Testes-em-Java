package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade > 0) {
            for (int i = 0; i < quantidade; i++) {
                produtos.add(produto);
            }
        } else {
            throw new QuantidadeInvalidaException("Quantidade invalida!");
        }
    }

    public BigDecimal getSubtotal() {
        BigDecimal subtotal = new BigDecimal("0.00");
        for (Produto produto : produtos) {
            subtotal = subtotal.add(produto.getPrecoUnitario());
        }
        return subtotal.setScale(2);
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {
        BigDecimal total = new BigDecimal("0.00");
        for (Produto produto : produtos) {
            total = total.add(produto.getPrecoUnitario());
        }
        if (politica.aplicar(total).compareTo(BigDecimal.ZERO) < 0) {
            return new BigDecimal("0.00");
        }
        return politica.aplicar(total).setScale(2);

    }

    public int getTotalItens() {
        return produtos.size();
    }
}
