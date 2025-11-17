package br.icev.vendas;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Pedido {
    public enum Status { PAGO }
    String codigoAutorizacao;
    BigDecimal totalPago;
    Status status;
    Map<String, Integer> itensPorCodigo;

    public Pedido(Map<String, Integer> itensPorCodigo, BigDecimal totalPago,
                  String codigoAutorizacao, Status status) {
        this.codigoAutorizacao = codigoAutorizacao;
        this.totalPago = totalPago;
        this.status = status;
        this.itensPorCodigo = itensPorCodigo;

    }

    public BigDecimal getTotalPago() {
        return this.totalPago;
    }
    public String getCodigoAutorizacao() {
        return codigoAutorizacao;
    }
    public Status getStatus() {
        return status;
    }
    public int getQuantidadeItem(String codigo) {
        return itensPorCodigo.get(codigo);
    }
}
