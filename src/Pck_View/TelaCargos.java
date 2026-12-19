package Pck_View;

import PckControl.ControlCargo;
import Pck_Model.ModelCargo;

import javax.naming.ldap.Control;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TelaCargos extends JFrame {

    private JButton btnVoltar = new JButton("Voltar");
    private JTextField txtIdCargo = new JTextField();
    private JTextField txtCargo = new JTextField();
    private JTextField txtLoginCargo = new JTextField();
    private JPasswordField txtSenhaCargo = new JPasswordField();
    private JButton btnAdicionar = new JButton("Adicionar");
    private JButton btnAlterar = new JButton("Alterar");
    private JButton btnRemover = new JButton("Remover");
    private JButton btnConsultar = new JButton("Consultar");

    private String[] opcoesCargo = {"Caixa", "Cozinha"};
    private DefaultComboBoxModel<String> modelCargo = new DefaultComboBoxModel<>();
    private JComboBox<String> comboCargo = new JComboBox<>(opcoesCargo);

    DefaultTableModel modelo = new DefaultTableModel();
    JTable tabela = new JTable(modelo);

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);
    private Font fonteLabel = new Font("Arial", Font.BOLD, 15);

    ControlCargo control = new ControlCargo();

    public TelaCargos(){
        setTitle("Tela Cargos - PratoFácil");
        setSize(700, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        criarCampos();
        criarTabela();
        carregarTabela();
        eventos();
    }

    private void criarCampos(){
        btnVoltar.setBounds(5, 5, 100, 25);
        add(btnVoltar);

        JLabel lblIdCargo = new JLabel("ID Cargo");
        lblIdCargo.setBounds(50, 45, 150, 25);
        lblIdCargo.setFont(fonteLabel);
        add(lblIdCargo);

        txtIdCargo.setBounds(220, 45, 420, 25);
        txtIdCargo.setFont(fontePadrao);
        add(txtIdCargo);

        JLabel lblCargo = new JLabel("Cargo");
        lblCargo.setBounds(50, 75, 150, 25);
        lblCargo.setFont(fonteLabel);
        add(lblCargo);

        comboCargo.setBounds(220, 75, 420, 25);
        comboCargo.setFont(fontePadrao);
        add(comboCargo);

        JLabel lblLoginCargo = new JLabel("Login Cargo");
        lblLoginCargo.setBounds(50, 105, 150, 25);
        lblLoginCargo.setFont(fonteLabel);
        add(lblLoginCargo);

        txtLoginCargo.setBounds(220, 105, 420, 25);
        txtLoginCargo.setFont(fontePadrao);
        add(txtLoginCargo);

        JLabel lblSenhaCargo = new JLabel("Senha Cargo");
        lblSenhaCargo.setBounds(50, 135, 150, 25);
        lblSenhaCargo.setFont(fonteLabel);
        add(lblSenhaCargo);

        txtSenhaCargo.setBounds(220, 135, 420, 25);
        txtSenhaCargo.setFont(fontePadrao);
        add(txtSenhaCargo);

        btnAdicionar.setBounds(50, 540, 280, 40);
        btnAdicionar.setFont(fontePadrao);
        add(btnAdicionar);

        btnAlterar.setBounds(360, 540, 280, 40);
        btnAlterar.setFont(fontePadrao);
        add(btnAlterar);

        btnRemover.setBounds(50, 600, 280, 40);
        btnRemover.setFont(fontePadrao);
        add(btnRemover);

        btnConsultar.setBounds(360, 600, 280, 40);
        btnConsultar.setFont(fontePadrao);
        add(btnConsultar);
    }

    private void eventos(){
        btnVoltar.addActionListener(e -> { new TelaGerente().setVisible(true); dispose(); });

        btnAdicionar.addActionListener(e -> inserirCargo());

        btnAlterar.addActionListener(e -> alterarCargo());

        btnRemover.addActionListener(e -> removerCargo());

        btnConsultar.addActionListener(e -> carregarTabela());

        tabela.getSelectionModel().addListSelectionListener(e -> puxarInformacoes(e));
    }

    private void puxarInformacoes(ListSelectionEvent e){
        if (e.getValueIsAdjusting()) {
            return;
        }

        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            return;
        }

        int linhaModelo = tabela.convertRowIndexToModel(linhaSelecionada);

        txtIdCargo.setText(valorSeguro(modelo.getValueAt(linhaModelo, 0)));
        txtCargo.setText(valorSeguro(modelo.getValueAt(linhaModelo, 1)));
        txtLoginCargo.setText(valorSeguro(modelo.getValueAt(linhaModelo, 2)));
        txtSenhaCargo.setText(valorSeguro(modelo.getValueAt(linhaModelo, 3)));
    }

    private String valorSeguro(Object valor){
        return valor != null ? valor.toString() : "";
    }

    private void inserirCargo(){
        try {
            String cargo = comboCargo.getSelectedItem().toString();
            String login = txtLoginCargo.getText();
            String senha = new String(txtSenhaCargo.getPassword());
            control.inserir(cargo, login, senha);
            JOptionPane.showMessageDialog(null, "Cargo adicionado com sucesso!");
            limparCampos();
            carregarTabela();
        } catch(SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ao adicionar o cargo: " + erro.getMessage());
        }
    }

    private void removerCargo(){
        try {
            int id_cargo = Integer.parseInt(txtIdCargo.getText());
            control.excluir(id_cargo);
            limparCampos();
            JOptionPane.showMessageDialog(null, "Cargo removido com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao remover o cargo: " + erro.getMessage());
        }
    }

    private void alterarCargo(){
        try {
            String codigo = comboCargo.getSelectedItem().toString();
            String cargo = txtCargo.getText();
            String login = txtLoginCargo.getText();
            String senha = new String(txtSenhaCargo.getPassword());
            control.alterar(codigo, cargo, login, senha);
            limparCampos();
            JOptionPane.showMessageDialog(null, "Cargo alterado com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao alterar o cargo: " + erro.getMessage());
        }
    }

    private void criarTabela(){

        modelo.addColumn("ID");
        modelo.addColumn("CARGO");
        modelo.addColumn("LOGIN");
        modelo.addColumn("SENHA");

        JScrollPane painel = new JScrollPane(tabela);
        painel.setBounds(50, 210, 590, 310);
        add(painel);
    }

    private void carregarTabela(){
        try{
            modelo.setRowCount(0);
            ArrayList<ModelCargo> lista = control.listar();
            for(ModelCargo c : lista){
                modelo.addRow(new Object[]{c.getId_Cargo(),c.getCargo(),c.getLogin_Cargo(),c.getSenha_Cargo()});
            }
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, erro.getMessage());
        }
    }

    private void limparCampos(){

        txtIdCargo.setText("");
        txtCargo.setText("");
        txtLoginCargo.setText("");
        txtSenhaCargo.setText("");

    }
}
