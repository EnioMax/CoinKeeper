package br.com.cofrinho;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe Principal.
 * Contém o método main() e o menu de interação com o usuário.
 */
public class Principal {

    private static Scanner scanner = new Scanner(System.in);
    private static Cofrinho cofrinho = new Cofrinho();

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    adicionarMoeda();
                    break;
                case 2:
                    removerMoeda();
                    break;
                case 3:
                    cofrinho.listagemMoedas();
                    break;
                case 4:
                    exibirTotalConvertido();
                    break;
                case 0:
                    System.out.println("Encerrando o programa. Obrigado por usar o Cofrinho!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    //Exibe o menu principal de opções.
 
    private static void exibirMenuPrincipal() {
        System.out.println("\n--- Menu Cofrinho ---");
        System.out.println("1 - Adicionar Moeda");
        System.out.println("2 - Remover Moeda");
        System.out.println("3 - Listar Moedas");
        System.out.println("4 - Calcular Total Convertido para Real");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    /**
     * Lê a opção do menu
     * trata possíveis erros de entrada.
     * retorn a opção escolhida pelo usuário.
     */
    private static int lerOpcao() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next(); // Limpa o buffer de entrada
            return -1; // Retorna um valor inválido
        }
    }

    //Exibe o menu de tipos de moeda.
    
    private static void exibirMenuMoedas() {
        System.out.println("\n--- Tipos de Moeda ---");
        System.out.println("1 - Real (BRL)");
        System.out.println("2 - Dólar (USD)");
        System.out.println("3 - Euro (EUR)");
        System.out.print("Escolha o tipo de moeda: ");
    }

    //Adiciona uma moeda ao cofrinho.

    private static void adicionarMoeda() {
        exibirMenuMoedas();
        int tipoMoeda = lerOpcao();

        if (tipoMoeda < 1 || tipoMoeda > 3) {
            System.out.println("Tipo de moeda inválido.");
            return;
        }

        System.out.print("Digite o valor da moeda: ");
        double valor;
        try {
            valor = scanner.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Valor inválido. Tente novamente.");
            scanner.next(); // Limpa o buffer
            return;
        }

        Moeda novaMoeda = null;
        switch (tipoMoeda) {
            case 1:
                novaMoeda = new Real(valor);
                break;
            case 2:
                novaMoeda = new Dolar(valor);
                break;
            case 3:
                novaMoeda = new Euro(valor);
                break;
        }

        if (novaMoeda != null) {
            cofrinho.adicionar(novaMoeda);
            System.out.println("Moeda adicionada com sucesso: " + novaMoeda.info());
        }
    }

    //Remove uma moeda do cofrinho.
    
    private static void removerMoeda() {
        exibirMenuMoedas();
        int tipoMoeda = lerOpcao();

        if (tipoMoeda < 1 || tipoMoeda > 3) {
            System.out.println("Tipo de moeda inválido.");
            return;
        }

        System.out.print("Digite o valor da moeda a ser removida: ");
        double valor;
        try {
            valor = scanner.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Valor inválido. Tente novamente.");
            scanner.next(); // Limpa o buffer
            return;
        }

        Moeda moedaParaRemover = null;
        switch (tipoMoeda) {
            case 1:
                moedaParaRemover = new Real(valor);
                break;
            case 2:
                moedaParaRemover = new Dolar(valor);
                break;
            case 3:
                moedaParaRemover = new Euro(valor);
                break;
        }

        if (moedaParaRemover != null) {
            if (cofrinho.remover(moedaParaRemover)) {
                System.out.println("Moeda removida com sucesso: " + moedaParaRemover.info());
            } else {
                System.out.println("Erro: Moeda não encontrada no cofrinho.");
            }
        }
    }

    //Exibe o valor total convertido para Real.
    
    private static void exibirTotalConvertido() {
        double total = cofrinho.totalConvertido();
        System.out.println("\n--- Total no Cofrinho ---");
        System.out.println("O valor total convertido para Real é: R$ " + String.format("%.2f", total));
        System.out.println("--------------------------");
    }
}
