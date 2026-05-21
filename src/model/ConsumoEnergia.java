package model;

public class ConsumoEnergia {

    private double consumoMensal;
    private double valorConta;

    public ConsumoEnergia(double consumoMensal, double valorConta) {
        this.consumoMensal = consumoMensal;
        this.valorConta = valorConta;
    }

    public double getConsumoMensal() {
        return consumoMensal;
    }

    public void setConsumoMensal(double consumoMensal) {
        this.consumoMensal = consumoMensal;
    }

    public double getValorConta() {
        return valorConta;
    }

    public void setValorConta(double valorConta) {
        this.valorConta = valorConta;
    }
}