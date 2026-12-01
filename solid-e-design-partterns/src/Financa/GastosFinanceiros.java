package Financa;

import java.time.LocalDate;
import java.util.List;

public class GastosFinanceiros {
    private String nomeDoGasto;
    private double valorGastoDoDia;
    private LocalDate dataDoGasto;
    private boolean gastoPagoOuNao;
    List<GastosDoCartaoDeCredito> cartaoDeCredito;

    public GastosFinanceiros(String nomeDoGasto, double valorGastoDoDia, LocalDate dataDoGasto, boolean gastoPagoOuNao, List<GastosDoCartaoDeCredito> cartaoDeCredito) {
        this.nomeDoGasto = nomeDoGasto;
        this.valorGastoDoDia = valorGastoDoDia;
        this.dataDoGasto = dataDoGasto;
        this.gastoPagoOuNao = gastoPagoOuNao;
        this.cartaoDeCredito = cartaoDeCredito;
    }

    public String getNomeDoGasto() {
        return nomeDoGasto;
    }

    public double getValorGastoDoDia() {
        return valorGastoDoDia;
    }

    public LocalDate getDataDoGasto() {
        return dataDoGasto;
    }

    public boolean isGastoPagoOuNao() {
        return gastoPagoOuNao;
    }

    public List<GastosDoCartaoDeCredito> getCartaoDeCredito() {
        return cartaoDeCredito;
    }
}
