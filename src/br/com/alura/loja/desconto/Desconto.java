package br.com.alura.loja.desconto;

import br.com.alura.loja.orcamento.Oracamento;

import java.math.BigDecimal;

public abstract class Desconto {

    protected Desconto proximo;

    public Desconto(Desconto proximo) {
        this.proximo = proximo;
    }

    public abstract BigDecimal calcular(Oracamento oracamento);
}
