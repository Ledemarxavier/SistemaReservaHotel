package hotel;

public class Suite extends Quarto {
    public Suite(int numero) {
        super(numero, 4, 350.0);
    }

    @Override
    public double calcularPreco(int dias) {
        return getPrecoDiaria() * dias;
    }
}
