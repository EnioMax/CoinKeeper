package br.com.cofrinho;

/**
 * Classe abstrata Moeda.
 * Serve como classe base para todas as moedas (Real, Dolar, Euro).
 * Uso da classe abstrata,fundamental para aplicar o conceito de Herança e Polimorfismo.
 */
public abstract class Moeda {

    // Atributo que armazena o valor da moeda.
    protected double valor;

    /**
     * Construtor da classe Moeda.
     * parametro valor O valor nominal da moeda.
     */
    public Moeda(double valor) {
        this.valor = valor;
    }

    /**
     * Método abstrato para converter o valor da moeda para Real (BRL).
     * Este método DEVE ser implementado por todas as subclasses (Polimorfismo).
     * return O valor da moeda convertido para Real.
     */
    public abstract double converterParaReal();

    /**
     * Método para exibir informações detalhadas sobre a moeda.
     * return Uma string com o nome da moeda e seu valor.
     */
    public String info() {
        // O nome da moeda será o nome simples da classe, "Dolar".
        return this.getClass().getSimpleName() + " - Valor: " + String.format("%.2f", valor);
    }

    /**
     * Sobrescreve o método equals para permitir a comparação de moedas.
     * Duas moedas são consideradas iguais se tiverem o mesmo valor e forem da mesma classe.
     * @param obj O objeto a ser comparado.
     * @return true se as moedas forem iguais, false caso contrário.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        // Verifica se o objeto é da mesma classe.
        if (getClass() != obj.getClass())
            return false;
        Moeda other = (Moeda) obj;
        // Compara o valor da moeda.
        if (Double.doubleToLongBits(valor) != Double.doubleToLongBits(other.valor))
            return false;
        return true;
    }

    // Getters e Setters (Encapsulamento)
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}

