package br.com.alura.loja.desconto;

import br.com.alura.loja.orcamento.Oracamento;

import java.math.BigDecimal;

public class SemDesconto extends  Desconto {

    public SemDesconto() {
        super(null);
    }

    public BigDecimal calcular(Oracamento oracamento) {
        return BigDecimal.ZERO;
    }
}
