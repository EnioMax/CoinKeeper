package br.com.cofrinho;

/**
 * Classe Dolar.
 * Herdada da Classe Moeda e implementa o método de conversão para Real.
 */
public class Dolar extends Moeda {

    // Taxa de câmbio fixa para o exercício.
    private static final double TAXA_CONVERSAO = 5.35; // R$ 5,35 por 1 USD

    /**
     * Construtor da classe Dolar.
     * parametro valor O valor em Dólar.
     */
    public Dolar(double valor) {
        super(valor);
    }

    /**
     * Implementação do método polimórfico.
     * Converte o valor em Dólar para Real.
     * return O valor em Real.
     */
    @Override
    public double converterParaReal() {
        return this.valor * TAXA_CONVERSAO;
    }

    /**
     * Sobrescreve o método info() para incluir a taxa de conversão.
     */
    @Override
    public String info() {
        return super.info() + " (Taxa: R$ " + String.format("%.2f", TAXA_CONVERSAO) + ")";
    }
}
