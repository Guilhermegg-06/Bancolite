package bancoolit;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BancoGUI extends JFrame {
    private Banco banco = new Banco();

    public BancoGUI() {
        setTitle("💳 BancoLite - Simulador Digital");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(5, 1, 10, 10));

        JButton btnCriar = new JButton("Criar Conta");
        JButton btnDepositar = new JButton("Depositar");
        JButton btnSacar = new JButton("Sacar");
        JButton btnTransferir = new JButton("Transferir");
        JButton btnListar = new JButton("Listar Contas");

        painel.add(btnCriar);
        painel.add(btnDepositar);
        painel.add(btnSacar);
        painel.add(btnTransferir);
        painel.add(btnListar);

        add(painel);

        btnCriar.addActionListener(e -> criarConta());
        btnDepositar.addActionListener(e -> depositar());
        btnSacar.addActionListener(e -> sacar());
        btnTransferir.addActionListener(e -> transferir());
        btnListar.addActionListener(e -> listar());
    }

    private void criarConta() {
        String nome = JOptionPane.showInputDialog("Nome do Titular:");
        String tipo = JOptionPane.showInputDialog("Tipo (1 - Corrente, 2 - Poupança):");
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Número da Conta:"));
        double saldo = Double.parseDouble(JOptionPane.showInputDialog("Saldo inicial:"));

        Conta conta;
        if (tipo.equals("1")) conta = new ContaCorrente(nome, numero, saldo);
        else conta = new ContaPoupanca(nome, numero, saldo);

        banco.adicionarConta(conta);
        JOptionPane.showMessageDialog(null, "Conta criada com sucesso!");
    }

    private void depositar() {
        try {
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Número da conta:"));
            double valor = Double.parseDouble(JOptionPane.showInputDialog("Valor do depósito:"));
            Conta c = banco.buscarConta(numero);
            c.depositar(valor);
            JOptionPane.showMessageDialog(null, "Depósito realizado! Saldo: R$" + c.getSaldo());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void sacar() {
        try {
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Número da conta:"));
            double valor = Double.parseDouble(JOptionPane.showInputDialog("Valor do saque:"));
            Conta c = banco.buscarConta(numero);
            c.sacar(valor);
            JOptionPane.showMessageDialog(null, "Saque realizado! Saldo: R$" + c.getSaldo());
        } catch (SaldoInsuficienteException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void transferir() {
        try {
            int origem = Integer.parseInt(JOptionPane.showInputDialog("Conta origem:"));
            int destino = Integer.parseInt(JOptionPane.showInputDialog("Conta destino:"));
            double valor = Double.parseDouble(JOptionPane.showInputDialog("Valor da transferência:"));

            Conta c1 = banco.buscarConta(origem);
            Conta c2 = banco.buscarConta(destino);
            c1.transferir(c2, valor);

            JOptionPane.showMessageDialog(null, "Transferência realizada com sucesso!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void listar() {
        StringBuilder sb = new StringBuilder("Contas:\n");
        for (Conta c : banco.listarContas()) {
            sb.append("Conta nº ").append(c.getNumero())
              .append(" - ").append(c.getTitular())
              .append(" | Saldo: R$").append(c.getSaldo()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
