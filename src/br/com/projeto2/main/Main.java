package br.com.projeto2.main;

import br.com.projeto2.patterns.singleton.Carrinho;
import br.com.projeto2.patterns.factory.*;
import br.com.projeto2.patterns.strategy.*;
import br.com.projeto2.patterns.observer.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Carrinho carrinho = Carrinho.getInstancia();

        Pedido pedido = new Pedido();
        pedido.adicionarObservador(new Cliente("João"));
        pedido.adicionarObservador(new Estoque());

        System.out.println("=== Sistema de Pedidos Online (Apenas Ilustrativo)===");

        boolean rodando = true;
        while (rodando) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Adicionar item ao carrinho");
            System.out.println("2 - Listar itens do carrinho");
            System.out.println("3 - Calcular frete");
            System.out.println("4 - Escolher tipo de pagamento");
            System.out.println("5 - Atualizar status do pedido");
            System.out.println("0 - Sair");

            System.out.print("Opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o nome do item: ");
                    String item = scanner.nextLine();
                    carrinho.adicionarItem(item);
                    System.out.println("Item adicionado!");
                }
                case 2 -> carrinho.listarItens();
                case 3 -> {
                    System.out.println("Escolha tipo de frete: 1 - Normal, 2 - Expresso");
                    int tipoFrete = scanner.nextInt();
                    FreteStrategy frete = (tipoFrete == 2) ? new FreteExpresso() : new FreteNormal();
                    System.out.print("Digite o peso total do pedido: ");
                    double peso = scanner.nextDouble();
                    double valorFrete = frete.calcularFrete(peso);
                    System.out.println("Valor do frete: R$ " + valorFrete);
                }
                case 4 -> {
                    System.out.println("Escolha tipo de pagamento: cartao / boleto");
                    String tipoPagamento = scanner.next();
                    Pagamento pagamento = PagamentoFactory.criarPagamento(tipoPagamento);
                    System.out.print("Digite o valor do pedido: ");
                    double valor = scanner.nextDouble();
                    pagamento.pagar(valor);
                }
                case 5 -> {
                    System.out.println("Digite novo status do pedido: ");
                    scanner.nextLine(); // limpar buffer
                    String status = scanner.nextLine();
                    pedido.setStatus(status);
                }
                case 0 -> {
                    System.out.println("Saindo...");
                    rodando = false;
                }
                default -> System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}
