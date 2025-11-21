package br.com.projeto2.patterns.observer;

public class Cliente implements Observador {
    private String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String status) {
        System.out.println("Cliente " + nome + " recebeu atualização do pedido: " + status);
    }
}
