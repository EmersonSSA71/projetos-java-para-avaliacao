package Financa;

import java.time.LocalDate;

public class GastosDoCartaoDeCredito {
    private String nomeDoCartão;
    private LocalDate dataDeVencimento;
    private long valorTotalDaFatura;

    public GastosDoCartaoDeCredito(String nomeDoCartão, LocalDate dataDeVencimento, long valorTotalDaFatura) {
        this.nomeDoCartão = nomeDoCartão;
        this.dataDeVencimento = dataDeVencimento;
        this.valorTotalDaFatura = valorTotalDaFatura;
    }

    public String getNomeDoCartão() {
        return nomeDoCartão;
    }

    public LocalDate getDataDeVencimento() {
        return dataDeVencimento;
    }

    public long getValorTotalDaFatura() {
        return valorTotalDaFatura;
    }
}
