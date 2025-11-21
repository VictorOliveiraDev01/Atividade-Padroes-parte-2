package br.com.projeto2.patterns.strategy;


public class FreteNormal implements FreteStrategy {
    @Override
    public double calcularFrete(double peso) {
        return peso * 5;
    }
}
