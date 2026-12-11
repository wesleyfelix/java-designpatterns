package br.com.alura.loja.desconto;


import br.com.alura.loja.orcamento.Oracamento;

import java.math.BigDecimal;

public class CalculadoraDeDescontos {

    public BigDecimal calcular(Oracamento oracamento) {
        Desconto desconto = new DescontoParaOrcamentoComMaisDeCincoItens(
                new DescontoParaOrcamentoComValorMaiorQueQuinhentos(new SemDesconto()));

        return desconto.calcular(oracamento);
    }
}
