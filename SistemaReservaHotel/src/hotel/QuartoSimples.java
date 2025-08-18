package hotel;

public class QuartoSimples extends Quarto {
    public QuartoSimples(int numero) {
        super(numero, 1, 100.0);
    }

    @Override
    public double calcularPreco(int dias) {
        return getPrecoDiaria() * dias;
    }
}
