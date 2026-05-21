package view;

import model.Usuario;
import model.ConsumoEnergia;
import service.CalculadoraEconomia;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaInicial extends JFrame implements ActionListener{

    private JTextField campoNome,campoConsumo,campoConta;

    private JButton botaoInicio,botaoSimulacao,botaoResultado,botaoSobre,botaoCalcular;

    private CardLayout cardLayout;

    private JPanel painelCentral,painelInicio,painelSimulacao,painelResultado,painelSobre;

    private JPanel containerResultados;

    public TelaInicial(){

        setTitle("Simulador de Energia Solar");

        setSize(1400,850);

        setMinimumSize(new Dimension(1200,750));

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(220,255,220));

        JPanel menu=new JPanel();

        menu.setLayout(null);

        menu.setBackground(new Color(34,139,34));

        menu.setPreferredSize(new Dimension(240,getHeight()));

        add(menu,BorderLayout.WEST);

        JLabel logo=new JLabel("ECO ENERGY");

        logo.setForeground(Color.WHITE);

        logo.setFont(new Font("Arial",Font.BOLD,26));

        logo.setBounds(25,40,200,40);

        menu.add(logo);

        botaoInicio=new JButton("Início");

        botaoInicio.setBounds(20,140,190,45);

        botaoInicio.addActionListener(this);

        menu.add(botaoInicio);

        botaoSimulacao=new JButton("Simulação");

        botaoSimulacao.setBounds(20,210,190,45);

        botaoSimulacao.addActionListener(this);

        menu.add(botaoSimulacao);

        botaoResultado=new JButton("Resultados");

        botaoResultado.setBounds(20,280,190,45);

        botaoResultado.addActionListener(this);

        menu.add(botaoResultado);

        botaoSobre=new JButton("Sobre");

        botaoSobre.setBounds(20,350,190,45);

        botaoSobre.addActionListener(this);

        menu.add(botaoSobre);

        cardLayout=new CardLayout();

        painelCentral=new JPanel(cardLayout);

        add(painelCentral,BorderLayout.CENTER);

        criarPainelInicio();

        criarPainelSimulacao();

        criarPainelResultado();

        criarPainelSobre();

        painelCentral.add(painelInicio,"inicio");

        painelCentral.add(painelSimulacao,"simulacao");

        painelCentral.add(painelResultado,"resultado");

        painelCentral.add(painelSobre,"sobre");

        cardLayout.show(painelCentral,"inicio");

        setVisible(true);
    }

    public void criarPainelInicio(){

        painelInicio=new JPanel();

        painelInicio.setBackground(new Color(240,255,240));

        painelInicio.setLayout(null);

        JLabel titulo=new JLabel("Sustentabilidade com Energia Solar");

        titulo.setFont(new Font("Arial",Font.BOLD,34));

        titulo.setForeground(new Color(0,100,0));

        titulo.setBounds(140,100,700,50);

        painelInicio.add(titulo);

        JTextArea texto=new JTextArea();

        texto.setText(
                "A energia solar é uma das principais alternativas sustentáveis para reduzir os impactos ambientais causados pela geração tradicional de energia elétrica.\n\n"+
                        "Com a instalação de placas solares, residências podem diminuir significativamente os gastos com eletricidade, reduzir a emissão de gases poluentes e contribuir diretamente para a preservação do meio ambiente.\n\n"+
                        "Este sistema realiza uma análise energética residencial e calcula automaticamente quantas placas solares seriam necessárias para reduzir o consumo elétrico da residência, além de estimar os benefícios financeiros e ambientais dessa mudança."
        );

        texto.setFont(new Font("Arial",Font.PLAIN,22));

        texto.setWrapStyleWord(true);

        texto.setLineWrap(true);

        texto.setEditable(false);

        texto.setBackground(new Color(240,255,240));

        texto.setBounds(100,220,720,320);

        painelInicio.add(texto);
    }

    public void criarPainelSimulacao(){

        painelSimulacao=new JPanel();

        painelSimulacao.setBackground(new Color(245,255,245));

        painelSimulacao.setLayout(null);

        JLabel titulo=new JLabel("Simulação Energética");

        titulo.setFont(new Font("Arial",Font.BOLD,32));

        titulo.setForeground(new Color(0,100,0));

        titulo.setBounds(250,50,500,40);

        painelSimulacao.add(titulo);

        JLabel nome=new JLabel("Nome do Proprietário:");

        nome.setFont(new Font("Arial",Font.PLAIN,20));

        nome.setBounds(120,170,260,30);

        painelSimulacao.add(nome);

        campoNome=new JTextField();

        campoNome.setBounds(430,170,300,35);

        painelSimulacao.add(campoNome);

        JLabel consumo=new JLabel("Consumo médio mensal da residência (kWh):");

        consumo.setFont(new Font("Arial",Font.PLAIN,20));

        consumo.setBounds(120,260,420,30);

        painelSimulacao.add(consumo);

        campoConsumo=new JTextField();

        campoConsumo.setBounds(550,260,180,35);

        painelSimulacao.add(campoConsumo);

        JLabel conta=new JLabel("Valor médio da conta de luz (R$):");

        conta.setFont(new Font("Arial",Font.PLAIN,20));

        conta.setBounds(120,350,360,30);

        painelSimulacao.add(conta);

        campoConta=new JTextField();

        campoConta.setBounds(550,350,180,35);

        painelSimulacao.add(campoConta);

        botaoCalcular=new JButton("Realizar Simulação");

        botaoCalcular.setFont(new Font("Arial",Font.BOLD,18));

        botaoCalcular.setBounds(330,470,260,50);

        botaoCalcular.setBackground(new Color(50,205,50));

        botaoCalcular.addActionListener(this);

        painelSimulacao.add(botaoCalcular);
    }

    public void criarPainelResultado(){

        painelResultado=new JPanel(new BorderLayout());

        painelResultado.setBackground(new Color(240,255,240));

        JLabel titulo=new JLabel("Resultados das Simulações",SwingConstants.CENTER);

        titulo.setFont(new Font("Arial",Font.BOLD,30));

        titulo.setForeground(new Color(0,100,0));

        painelResultado.add(titulo,BorderLayout.NORTH);

        containerResultados=new JPanel();

        containerResultados.setLayout(new BoxLayout(containerResultados,BoxLayout.Y_AXIS));

        containerResultados.setBackground(new Color(240,255,240));

        JScrollPane scroll=new JScrollPane(containerResultados);

        scroll.getVerticalScrollBar().setUnitIncrement(20);

        painelResultado.add(scroll,BorderLayout.CENTER);
    }

    public void criarPainelSobre(){

        painelSobre=new JPanel(new BorderLayout());

        painelSobre.setBackground(new Color(240,255,240));

        JTextArea texto=new JTextArea();

        texto.setEditable(false);

        texto.setFont(new Font("Arial",Font.PLAIN,22));

        texto.setBackground(new Color(240,255,240));

        texto.setBorder(BorderFactory.createEmptyBorder(25,25,25,25));

        texto.setText(
                "Projeto APS desenvolvido em Java utilizando Programação Orientada a Objetos.\n\n"+
                        "O sistema analisa o consumo energético residencial e compara os impactos financeiros e ambientais da energia elétrica convencional com a utilização de energia solar.\n\n"+
                        "Tecnologias utilizadas:\n"+
                        "- Java\n"+
                        "- Swing\n"+
                        "- IntelliJ IDEA\n"+
                        "- Programação Orientada a Objetos"
        );

        painelSobre.add(texto,BorderLayout.CENTER);
    }

    private double limparNumero(String texto){

        texto=texto.replaceAll("[^0-9,\\.]","");

        texto=texto.replace(",", ".");

        return Double.parseDouble(texto);
    }

    @Override
    public void actionPerformed(ActionEvent e){

        if(e.getSource()==botaoInicio){

            cardLayout.show(painelCentral,"inicio");
        }

        if(e.getSource()==botaoSimulacao){

            cardLayout.show(painelCentral,"simulacao");
        }

        if(e.getSource()==botaoResultado){

            cardLayout.show(painelCentral,"resultado");
        }

        if(e.getSource()==botaoSobre){

            cardLayout.show(painelCentral,"sobre");
        }

        if(e.getSource()==botaoCalcular){

            try{

                String nome=campoNome.getText();

                double consumo=limparNumero(campoConsumo.getText());

                double conta=limparNumero(campoConta.getText());

                CalculadoraEconomia calculadora=new CalculadoraEconomia();

                int placas=calculadora.calcularQuantidadePlacas(consumo);

                double novaConta=
                        calculadora.calcularNovaConta(consumo,conta,placas);

                double economiaMensal=calculadora.calcularEconomiaMensal(conta,novaConta);

                double economiaAnual=calculadora.calcularEconomiaAnual(economiaMensal);

                double porcentagem=calculadora.calcularPorcentagemEconomia(conta,economiaMensal);

                double co2Atual=calculadora.calcularCO2Atual(consumo);

                double co2Solar=
                        calculadora.calcularCO2Solar(consumo,placas);

                double reducaoCO2=calculadora.calcularReducaoCO2(co2Atual,co2Solar);

                JPanel card=new JPanel();

                card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));

                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(34,139,34),3),
                        BorderFactory.createEmptyBorder(20,20,20,20)
                ));

                card.setBackground(Color.WHITE);

                card.setMaximumSize(new Dimension(820,1000));

                JLabel titulo=new JLabel("Resultado da Simulação - "+nome);

                titulo.setFont(new Font("Arial",Font.BOLD,22));

                titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

                JTextArea texto=new JTextArea();

                texto.setEditable(false);

                texto.setFont(new Font("Arial",Font.PLAIN,17));

                texto.setBackground(Color.WHITE);

                texto.setLineWrap(true);

                texto.setWrapStyleWord(true);

                texto.setText(

                        "\nCONSUMO ENERGÉTICO DA RESIDÊNCIA"+
                                "\nConsumo Médio Mensal: "+String.format("%.2f",consumo)+" kWh"+
                                "\n\nENERGIA ELÉTRICA COMUM"+
                                "\nGasto Mensal Atual: R$ "+String.format("%.2f",conta)+
                                "\nGasto Anual Atual: R$ "+String.format("%.2f",conta*12)+
                                "\nEmissão Anual de CO2: "+String.format("%.2f",co2Atual*12)+" kg"+

                                "\n\nSISTEMA SOLAR RECOMENDADO"+
                                "\nQuantidade Recomendada de Placas: "+placas+
                                "\nProdução Média Estimada: "+String.format("%.2f",placas*75.0)+" kWh/mês"+

                                "\n\nENERGIA SOLAR"+
                                "\nGasto Mensal com Energia Solar: R$ "+String.format("%.2f",novaConta)+
                                "\nGasto Anual com Energia Solar: R$ "+String.format("%.2f",novaConta*12)+
                                "\nEmissão Anual com Energia Solar: "+String.format("%.2f",co2Solar*12)+" kg"+

                                "\n\nCOMPARAÇÃO FINANCEIRA"+
                                "\nEconomia Mensal: R$ "+String.format("%.2f",economiaMensal)+
                                "\nEconomia Anual: R$ "+String.format("%.2f",economiaAnual)+
                                "\nRedução Total de Gastos: "+String.format("%.2f",porcentagem)+"%"+

                                "\n\nIMPACTO AMBIENTAL POSITIVO"+
                                "\nRedução Mensal de CO2: "+String.format("%.2f",reducaoCO2)+" kg"+
                                "\nRedução Anual de CO2: "+String.format("%.2f",reducaoCO2*12)+" kg"+
                                "\nQuantidade de CO2 que deixaria de ser emitida após a mudança para energia solar."
                );

                card.add(Box.createVerticalStrut(15));

                card.add(titulo);

                card.add(Box.createVerticalStrut(10));

                card.add(texto);

                card.add(Box.createVerticalStrut(30));

                containerResultados.add(Box.createVerticalStrut(15));

                containerResultados.add(card);

                containerResultados.revalidate();

                containerResultados.repaint();

                cardLayout.show(painelCentral,"resultado");

            }catch(Exception ex){

                JOptionPane.showMessageDialog(null,"Digite os dados corretamente.");
            }
        }
    }
}