package Entrega.Estrategy;

import Entrega.EstrategiaEntrega;

public class EntregaTaxaFixaEstrategy implements EstrategiaEntrega {

    private static final double entregaFixa = 10.0;

    @Override
    public double CalcularTx(double valorPedido, double distanciaEntregaKm) {
        return entregaFixa;
    }
}
