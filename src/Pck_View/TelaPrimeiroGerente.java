package Pck_View;

import PckControl.ControlCargo;

import javax.swing.*;
import java.awt.Font;

public class TelaPrimeiroGerente extends JFrame {

    private JButton btnCriarContaPG = new JButton("CRIAR CONTA");
    private JTextField txtLoginPG = new JTextField();
    private JPasswordField txtSenhaPG = new JPasswordField();
    private JTextField txtNomeRestaurante = new JTextField();

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);

    public TelaPrimeiroGerente(){
        setTitle("Tela Primeiro Gerente - Restaurante");
        setSize(700, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        criarCampos();
        eventos();
    }

    private void criarCampos(){
        JLabel lblLoginPG = new JLabel("LOGIN");
        lblLoginPG.setBounds(150, 100, 150, 50);
        lblLoginPG.setFont(fontePadrao);
        add(lblLoginPG);

        txtLoginPG.setBounds(225, 100, 300, 50);
        txtLoginPG.setFont(fontePadrao);
        add(txtLoginPG);

        JLabel lblSenhaPG = new JLabel("SENHA");
        lblSenhaPG.setBounds(150, 175, 150, 50);
        lblSenhaPG.setFont(fontePadrao);
        add(lblSenhaPG);

        txtSenhaPG.setBounds(225, 175, 300, 50);
        txtSenhaPG.setFont(fontePadrao);
        add(txtSenhaPG);

        JLabel lblNomeRestaurante = new JLabel("RESTAURANTE");
        lblNomeRestaurante.setBounds(150, 250, 150, 50);
        lblNomeRestaurante.setFont(fontePadrao);
        add(lblNomeRestaurante);

        txtNomeRestaurante.setBounds(300, 250, 225,50);
        txtNomeRestaurante.setFont(fontePadrao);
        add(txtNomeRestaurante);

        btnCriarContaPG.setBounds(150, 325, 300, 40);
        btnCriarContaPG.setFont(fontePadrao);
        add(btnCriarContaPG);
    }

    private void eventos(){
        btnCriarContaPG.addActionListener(e -> { criarGerente(); new TelaLogin().setVisible(true); dispose(); });
    }

    private void criarGerente(){
        try {
            String login = txtLoginPG.getText();
            String senha = new String(txtSenhaPG.getPassword());
            ControlCargo oCargo = new ControlCargo();
            oCargo.inserir("Gerente", login, senha);
            JOptionPane.showMessageDialog(null, "Conta criada com sucesso!");
        } catch (Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao criar um novo gerente: " + erro.getMessage());
        }
    }


}
