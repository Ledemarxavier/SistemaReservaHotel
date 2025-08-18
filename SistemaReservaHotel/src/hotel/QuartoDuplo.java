package hotel;

public class QuartoDuplo extends Quarto {
    public QuartoDuplo(int numero) {
        super(numero, 2, 180.0);
    }

    @Override
    public double calcularPreco(int dias) {
        return getPrecoDiaria() * dias;
    }
}
