package br.com.alura.loja.desconto;

import br.com.alura.loja.orcamento.Oracamento;

import java.math.BigDecimal;

public class DescontoParaOrcamentoComMaisDeCincoItens extends  Desconto {

    public DescontoParaOrcamentoComMaisDeCincoItens(Desconto proximo) {
        super(proximo);
    }

    public BigDecimal calcular(Oracamento oracamento) {
        if(oracamento.getQuantidadeItens() > 5){
            return oracamento.getValor().multiply(new BigDecimal("0.1"));
        }
        return proximo.calcular(oracamento);
    }
}
