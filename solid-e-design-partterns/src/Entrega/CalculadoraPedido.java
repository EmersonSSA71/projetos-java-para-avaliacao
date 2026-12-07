package Entrega;

public class CalculadoraPedido {

    private EstrategiaEntrega estrategiaEntrega;

    public void setEstrategiaEntrega(EstrategiaEntrega estrategiaEntrega) {
        this.estrategiaEntrega = estrategiaEntrega;
    }

    public double Calcular(double valorDoPedido, double distanciaEntregaKm) {
        if (estrategiaEntrega == null) {
            throw new IllegalStateException("Nenhuma estrategia foi definida");
        }
        return estrategiaEntrega.CalcularTx(valorDoPedido, distanciaEntregaKm);

    }
}
