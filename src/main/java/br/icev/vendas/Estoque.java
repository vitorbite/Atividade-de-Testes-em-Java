package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;

import java.util.HashMap;
import java.util.Map;

public class Estoque {
    private final Map <String, Integer> disponivel = new HashMap<String, Integer>();
    public void adicionarEstoque(String codigo, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade invalida!");
        }
        disponivel.put(codigo, quantidade);
    }

    public int getDisponivel(String codigo) {
        return disponivel.get(codigo);
    }

    public void reservar(String codigo, int quantidade)
            throws SemEstoqueException, QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade invalida!");
        }
        if (quantidade > disponivel.get(codigo)) {
            throw new SemEstoqueException("Quantidade invalida!");
        }
        int valor = disponivel.get(codigo) - quantidade;
        disponivel.put(codigo, valor);
    }
}
