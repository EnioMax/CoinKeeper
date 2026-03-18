package br.com.cofrinho;

/**
 * Classe Euro.
 * Herda de Moeda e implementa o método de conversão para Real.
 */
public class Euro extends Moeda {

    // Taxa de câmbio fixa para o exercício.
    private static final double TAXA_CONVERSAO = 6.22; // R$ 6,22 por 1 EUR

    /**
     * Construtor da classe Euro.
     * parametro valor O valor em Euro.
     */
    public Euro(double valor) {
        super(valor);
    }

    /**
     * Implementação do método polimórfico.
     * Converte o valor em Euro para Real.
     * return O valor em Real.
     */
    @Override
    public double converterParaReal() {
        return this.valor * TAXA_CONVERSAO;
    }

    //Sobrescreve o método info() para incluir a taxa de conversão.

    @Override
    public String info() {
        return super.info() + " (Taxa: R$ " + String.format("%.2f", TAXA_CONVERSAO) + ")";
    }
}
