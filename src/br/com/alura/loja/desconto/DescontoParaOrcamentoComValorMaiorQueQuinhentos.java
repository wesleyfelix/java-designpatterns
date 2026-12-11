package br.com.alura.loja.desconto;

import br.com.alura.loja.orcamento.Oracamento;

import java.math.BigDecimal;

public class DescontoParaOrcamentoComValorMaiorQueQuinhentos extends Desconto {

    public DescontoParaOrcamentoComValorMaiorQueQuinhentos(Desconto proximo) {
        super(proximo);
    }

    public BigDecimal calcular(Oracamento oracamento) {

        if(oracamento.getValor().compareTo(new BigDecimal("500")) > 0){
            return oracamento.getValor().multiply(new BigDecimal("0.05"));
        }

        return proximo.calcular(oracamento);
    }
}
