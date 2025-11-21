package br.com.projeto2.patterns.singleton;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private static Carrinho instanciaUnica;
    private List<String> itens;

    private Carrinho() {
        itens = new ArrayList<>();
    }

    public static Carrinho getInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new Carrinho();
        }
        return instanciaUnica;
    }

    public void adicionarItem(String item) {
        itens.add(item);
    }

    public void listarItens() {
        System.out.println("Itens no carrinho: " + itens);
    }
}
