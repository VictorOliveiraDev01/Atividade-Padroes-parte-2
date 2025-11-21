package br.com.projeto2.patterns.observer;

public class Estoque implements Observador {
    @Override
    public void atualizar(String status) {
        System.out.println("Estoque recebeu atualização do pedido: " + status);
    }
}
