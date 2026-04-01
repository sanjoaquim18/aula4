package Exercicio;

public class Pagamento {

    private double valorFinal;

    public double pagarAVista(double total) {
        valorFinal = total * 0.95;
        return valorFinal;
    }

    public double pagarCredito(double total) {
        valorFinal = total;
        return valorFinal;
    }

    public double calcularParcela() {
        return valorFinal / 3;
    }

    public double calcularTroco(double pago) {
        return pago - valorFinal;
    }

    public double getValorFinal() {
        return valorFinal;
    }
}
