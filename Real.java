package br.com.cofrinho;

/**
 * Classe Real.
 * Herdada da Classe Moeda. A conversão para Real é o próprio valor.
 */
public class Real extends Moeda {

    /**
     * Construtor da classe Real.
     * parametro valor O valor em Real.
     */
    public Real(double valor) {
        super(valor);
    }

    /**
     * Implementação do método polimórfico.
     * O valor em Real já é o valor convertido.
     * return O próprio valor em Real.
     */
    @Override
    public double converterParaReal() {
        return this.valor;
    }
}
