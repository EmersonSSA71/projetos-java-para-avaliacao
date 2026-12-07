package Entrega;
import Entrega.Estrategy.EntregaTaxaFixaEstrategy;
import Entrega.Estrategy.EntregaPorDistanciaEstrategy;

public class Main {
    public static void main(String[] args) {

        CalculadoraPedido calcularPedido = new CalculadoraPedido();

        double valorPedido = 200;
        double distanciaKm = 15;

        calcularPedido.setEstrategiaEntrega(new EntregaTaxaFixaEstrategy());
        System.out.printf("Taxa fixa: R$ %.2f%n",
                calcularPedido.Calcular(valorPedido, distanciaKm));

        calcularPedido.setEstrategiaEntrega(new EntregaPorDistanciaEstrategy());
        System.out.printf("Taxa por distancia (%.1f km): R$ %.2f%n",
                distanciaKm, calcularPedido.Calcular(valorPedido, distanciaKm));

    }


}

