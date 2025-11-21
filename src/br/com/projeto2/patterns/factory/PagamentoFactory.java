package br.com.projeto2.patterns.factory;

public class PagamentoFactory {
    public static Pagamento criarPagamento(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "cartao" -> new CartaoCredito();
            case "boleto" -> new Boleto();
            default -> throw new IllegalArgumentException("Tipo de pagamento inválido");
        };
    }
}
