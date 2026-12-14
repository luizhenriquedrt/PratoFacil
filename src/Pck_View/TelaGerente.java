package Pck_View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class TelaGerente extends JFrame {

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);

    private JButton btnFuncionarios = new JButton("FUNCIONARIOS");
    private JButton btnCargos = new JButton("CARGOS");
    private JButton btnEstoque = new JButton("ESTOQUE");
    private JButton btnCardapio = new JButton("CARDÁPIO");
    private JButton btnReceitas = new JButton("RECEITAS");
    private JButton btnSairGerente = new JButton("SAIR");

    public TelaGerente(){
        setTitle("Tela Gerente - PratoFácil");
        setSize(700, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        criarCampos();
        eventos();
    }

    private void criarCampos(){
        JLabel lblMenuGerente = new JLabel("ADMINISTRADOR");
        lblMenuGerente.setBounds(265, 20, 200, 30);
        lblMenuGerente.setFont(fontePadrao);
        add(lblMenuGerente);

        btnFuncionarios.setBounds(150, 110, 400, 50);
        btnFuncionarios.setFont(fontePadrao);
        add(btnFuncionarios);

        btnCargos.setBounds(150, 180, 400, 50);
        btnCargos.setFont(fontePadrao);
        add(btnCargos);

        btnEstoque.setBounds(150, 250, 400, 50);
        btnEstoque.setFont(fontePadrao);
        add(btnEstoque);

        btnCardapio.setBounds(150, 320, 400, 50);
        btnCardapio.setFont(fontePadrao);
        add(btnCardapio);

        btnReceitas.setBounds(150, 390, 400, 50);
        btnReceitas.setFont(fontePadrao);
        add(btnReceitas);

        btnSairGerente.setBounds(250, 570, 200, 50);
        btnSairGerente.setFont(fontePadrao);
        add(btnSairGerente);
    }

    private void eventos(){
        btnSairGerente.addActionListener(e -> { new TelaLogin().setVisible(true); dispose(); });

        btnFuncionarios.addActionListener(e -> { new TelaFuncionarios().setVisible(true); dispose(); });

        btnEstoque.addActionListener(e -> { new TelaEstoque().setVisible(true); dispose(); });

        btnCargos.addActionListener(e -> { new TelaCargos().setVisible(true); dispose(); });

        btnCardapio.addActionListener(e -> { new TelaCardapio().setVisible(true); dispose(); });

        btnReceitas.addActionListener(e -> { new TelaReceitas().setVisible(true); dispose(); });
    }

}
