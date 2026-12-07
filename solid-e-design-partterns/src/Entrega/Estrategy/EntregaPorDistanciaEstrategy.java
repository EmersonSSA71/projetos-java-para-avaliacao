package Entrega.Estrategy;

import Entrega.EstrategiaEntrega;

public class EntregaPorDistanciaEstrategy implements EstrategiaEntrega {

    private static final double valorFixo = 7.5;
    private static final double valorPorDistancia = 1.5;

    @Override
    public double CalcularTx(double valorPedido, double distanciaEntregaKm) {
        return valorFixo + (distanciaEntregaKm * valorPorDistancia);
    }


}
