package Financa;
import Financa.Builder.GastosDoCartaoDeCreditoBuilder;
import Financa.Builder.GastosFinanceirosBuilder;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GastosDoCartaoDeCredito faturaCartao = GastosDoCartaoDeCreditoBuilder.gerar()
                .nomeDoCartão("Nubank")
                .dataDeVencimento(LocalDate.of(2026, 12, 10))
                .valorTotalDaFatura(1250L)
                .build();

        GastosFinanceiros gastoComCartao = GastosFinanceirosBuilder.create()
                .nomeDoGasto("Compras do mês")
                .valorGastoDoDia(1250.0)
                .dataDoGasto(LocalDate.of(2026, 12, 1))
                .gastoPagoOuNao(false)
                .GastosDoCartaoDeCredito(List.of(faturaCartao))
                .build();

        GastosFinanceiros gastoAvista = GastosFinanceirosBuilder.create()
                .nomeDoGasto("Combustível / abastecimento")
                .valorGastoDoDia(45.0)
                .dataDoGasto(LocalDate.of(2026, 12, 1))
                .gastoPagoOuNao(true)
                .build();

        System.out.println("Fatura: " + faturaCartao.getNomeDoCartão() + " | R$ " + faturaCartao.getValorTotalDaFatura());
        System.out.println("Gasto 1: " + gastoComCartao.getNomeDoGasto() + " | Pago: " + gastoComCartao.isGastoPagoOuNao());
        System.out.println("Gasto 2: " + gastoAvista.getNomeDoGasto() + " | Pago: " + gastoAvista.isGastoPagoOuNao());
    }
}