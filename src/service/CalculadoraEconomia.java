package service;

public class CalculadoraEconomia{

    private static final double GERACAO_POR_PLACA=75.0;

    private static final double CO2_POR_KWH=0.084;

    public int calcularQuantidadePlacas(double consumo){

        return(int)Math.ceil(consumo/GERACAO_POR_PLACA);
    }

    public double calcularNovaConta(double consumo,double conta,int placas){

        double geracaoSolar=placas*GERACAO_POR_PLACA;

        double consumoRestante=consumo-geracaoSolar;

        if(consumoRestante<0){

            consumoRestante=0;
        }

        double valorPorKwh=conta/consumo;

        double novaConta=consumoRestante*valorPorKwh;

        novaConta+=50;

        return novaConta;
    }

    public double calcularEconomiaMensal(double conta,double novaConta){

        return conta-novaConta;
    }

    public double calcularEconomiaAnual(double economiaMensal){

        return economiaMensal*12;
    }

    public double calcularPorcentagemEconomia(double conta,double economia){

        return(economia/conta)*100;
    }

    public double calcularCO2Atual(double consumo){

        return consumo*CO2_POR_KWH;
    }

    public double calcularCO2Solar(double consumo,int placas){

        double geracaoSolar=placas*GERACAO_POR_PLACA;

        double restante=consumo-geracaoSolar;

        if(restante<0){

            restante=0;
        }

        return restante*CO2_POR_KWH;
    }

    public double calcularReducaoCO2(double atual,double solar){

        return atual-solar;
    }
}