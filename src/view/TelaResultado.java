package view;

import model.Usuario;
import model.ConsumoEnergia;
import model.EnergiaSolar;

import javax.swing.*;
import java.awt.*;

public class TelaResultado extends JFrame {

    public TelaResultado(
            Usuario usuario,
            ConsumoEnergia consumo,
            EnergiaSolar solar,
            double economiaMensal,
            double economiaAnual,
            double porcentagem,
            double retorno,
            double co2
    ) {

        setTitle("Resultado");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Resultado da Simulação");
        titulo.setBounds(120, 20, 300, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        add(titulo);

        JLabel nome = new JLabel("Usuário: " + usuario.getNome());
        nome.setBounds(50, 80, 400, 25);
        add(nome);

        JLabel conta = new JLabel("Conta Atual: R$ " + consumo.getValorConta());
        conta.setBounds(50, 120, 400, 25);
        add(conta);

        JLabel placas = new JLabel("Placas Solares: " + solar.getQuantidadePlacas());
        placas.setBounds(50, 160, 400, 25);
        add(placas);

        JLabel mensal = new JLabel("Economia Mensal: R$ " + economiaMensal);
        mensal.setBounds(50, 200, 400, 25);
        add(mensal);

        JLabel anual = new JLabel("Economia Anual: R$ " + economiaAnual);
        anual.setBounds(50, 240, 400, 25);
        add(anual);

        JLabel porcent = new JLabel("Economia: " + String.format("%.2f", porcentagem) + "%");
        porcent.setBounds(50, 280, 400, 25);
        add(porcent);

        JLabel retornoInvestimento =
                new JLabel("Retorno Investimento: "
                        + String.format("%.1f", retorno)
                        + " meses");

        retornoInvestimento.setBounds(50, 320, 400, 25);

        add(retornoInvestimento);

        JLabel reducao =
                new JLabel("Redução CO2: "
                        + String.format("%.2f", co2)
                        + " kg");

        reducao.setBounds(50, 360, 400, 25);

        add(reducao);

        setVisible(true);
    }
}