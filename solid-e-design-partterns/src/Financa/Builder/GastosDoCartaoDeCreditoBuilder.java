package Financa.Builder;

import Financa.GastosDoCartaoDeCredito;

import java.time.LocalDate;

public class GastosDoCartaoDeCreditoBuilder {

    private String nomeDoCartão;
    private LocalDate dataDeVencimento;
    private long valorTotalDaFatura;

    public static GastosDoCartaoDeCreditoBuilder gerar(){
        return new GastosDoCartaoDeCreditoBuilder();
    }

    public GastosDoCartaoDeCreditoBuilder nomeDoCartão (String nomeDoCartão){
        this.nomeDoCartão = nomeDoCartão;
        return this;
    }

    public GastosDoCartaoDeCreditoBuilder dataDeVencimento (LocalDate dataDeVencimento){
        this.dataDeVencimento = dataDeVencimento;
        return this;
    }

    public GastosDoCartaoDeCreditoBuilder valorTotalDaFatura (long valorTotalDaFatura){
        this.valorTotalDaFatura = valorTotalDaFatura;
        return this;
    }

    public GastosDoCartaoDeCredito build(){
        return new GastosDoCartaoDeCredito(nomeDoCartão, dataDeVencimento, valorTotalDaFatura);
    }
}
