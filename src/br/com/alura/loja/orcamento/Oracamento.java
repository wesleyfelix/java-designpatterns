package br.com.alura.loja.orcamento;

import java.math.BigDecimal;

public class Oracamento {

    private BigDecimal valor;
    private int quantidadeItens;

    public Oracamento(BigDecimal valor, int quantidadeItens) {
        this.valor = valor;
        this.quantidadeItens = quantidadeItens;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public int getQuantidadeItens() {
        return quantidadeItens;
    }
}
