package br.com.alura.loja;

import br.com.alura.loja.desconto.CalculadoraDeDescontos;
import br.com.alura.loja.orcamento.Oracamento;

import java.math.BigDecimal;

public class TestesDescontos {
    public static void main(String[] args) {

        Oracamento primeiro = new Oracamento(new BigDecimal("200"), 5);
        Oracamento segundo = new Oracamento(new BigDecimal("1000"), 1);

        CalculadoraDeDescontos calculadora = new CalculadoraDeDescontos();
        System.out.println(calculadora.calcular(primeiro));
        System.out.println(calculadora.calcular(segundo));
    }
}
