package hotel;

public abstract class Quarto {
    private int numero;
    private int capacidade;
    private double precoDiaria;

    public Quarto(int numero, int capacidade, double precoDiaria) {
        this.numero = numero;
        this.capacidade = capacidade;
        this.precoDiaria = precoDiaria;
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public abstract double calcularPreco(int dias);

    @Override
    public String toString() {
        return "Quarto " + numero + " - Capacidade: " + capacidade + " pessoas - R$" + precoDiaria + "/dia";
    }
}
