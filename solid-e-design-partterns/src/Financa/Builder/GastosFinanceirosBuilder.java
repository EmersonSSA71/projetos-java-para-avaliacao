package Financa.Builder;

import Financa.GastosDoCartaoDeCredito;
import Financa.GastosFinanceiros;

import java.time.LocalDate;
import java.util.List;

public class GastosFinanceirosBuilder {

    private String nomeDoGasto;
    private double valorGastoDoDia;
    private LocalDate dataDoGasto;
    private boolean gastoPagoOuNao;
    List<GastosDoCartaoDeCredito> cartaoDeCredito;

    public static GastosFinanceirosBuilder create(){
        return new GastosFinanceirosBuilder();
    }

    public GastosFinanceirosBuilder nomeDoGasto (String nomeDoGasto){
        this.nomeDoGasto = nomeDoGasto;
        return this;
    }

    public GastosFinanceirosBuilder valorGastoDoDia (double valorGastoDoDia){
        this.valorGastoDoDia = valorGastoDoDia;
        return this;
    }

    public GastosFinanceirosBuilder dataDoGasto (LocalDate dataDoGasto){
        this.dataDoGasto = dataDoGasto;
        return this;
    }

    public GastosFinanceirosBuilder  gastoPagoOuNao (boolean gastoPagoOuNao){
        this. gastoPagoOuNao =  gastoPagoOuNao;
        return this;
    }

    public GastosFinanceirosBuilder GastosDoCartaoDeCredito (List<GastosDoCartaoDeCredito> cartaoDeCredito){
        this.cartaoDeCredito = cartaoDeCredito;
        return this;
    }

    public GastosFinanceiros build(){
        return new GastosFinanceiros(nomeDoGasto, valorGastoDoDia, dataDoGasto, gastoPagoOuNao, cartaoDeCredito);
    }

}
