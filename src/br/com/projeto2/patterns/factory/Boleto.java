package br.com.projeto2.patterns.factory;

import br.com.projeto2.patterns.factory.Pagamento;

public class Boleto implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado via Boleto.");
    }
}
