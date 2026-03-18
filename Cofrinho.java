package br.com.cofrinho;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Cofrinho.
 * Gerencia a coleção de moedas e as operações.
 */
public class Cofrinho {

    // Coleção de moedas. O tipo é List<Moeda>, permitindo armazenar
    // objetos de qualquer subclasse de Moeda (Dolar, Euro, Real, etc.).
    // Isso é a essencial para o Polimorfismo.
    private List<Moeda> listaMoedas;

    /**
     * Construtor da classe Cofrinho.
     * Inicializa a lista de moedas.
     */
    public Cofrinho() {
        this.listaMoedas = new ArrayList<>();
    }

    //Adiciona uma moeda ao cofrinho.
 
    public void adicionar(Moeda moeda) {
        this.listaMoedas.add(moeda);
    }

    /**
     * Remove uma moeda específica do cofrinho.
     * O método equals na classe Moeda é usado para encontrar a moeda.
     * parametro moeda O objeto Moeda a ser removido.
     * return true se a moeda foi removida, false caso não.
     */
    public boolean remover(Moeda moeda) {
        return this.listaMoedas.remove(moeda);
    }

    /**
     * Lista todas as moedas presentes no cofrinho.
     * Utiliza o método info() de cada moeda, demonstrando o Polimorfismo.
     */
    public void listagemMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio.");
            return;
        }

        System.out.println("\n--- Moedas no Cofrinho ---");
        for (Moeda moeda : listaMoedas) {
            // O método info() é chamado. Qual implementação será executada
            // (Moeda, Dolar, Euro, Real) é decidido em tempo de execução.
            System.out.println(moeda.info());
        }
        System.out.println("--------------------------");
    }

    /**
     * Calcula o valor total do cofrinho convertido para Real.
     * A iteração e a chamada ao método converterParaReal() demonstram o Polimorfismo.
     * return O valor total em Real.
     */
    public double totalConvertido() {
        double total = 0;
        for (Moeda moeda : listaMoedas) {
            // O método converterParaReal() é chamado. O compilador sabe que
            // existe, mas a implementação correta (Dolar, Euro, Real) é
            // determinada em tempo de execução, o que é o Polimorfismo.
            total += moeda.converterParaReal();
        }
        return total;
    }
}
