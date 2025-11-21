package br.com.projeto2.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String status;
    private List<Observador> observadores = new ArrayList<>();

    public void adicionarObservador(Observador obs) {
        observadores.add(obs);
    }

    public void setStatus(String status) {
        this.status = status;
        notificarTodos();
    }

    private void notificarTodos() {
        for (Observador obs : observadores) {
            obs.atualizar(status);
        }
    }
}
