package Pck_View;

import PckControl.ControlCargo;
import PckControl.ControlFuncionario;
import Pck_Model.ModelCargo;
import Pck_Model.ModelFuncionario;

import javax.naming.ldap.Control;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TelaFuncionarios extends JFrame {

    private JTextField txtCodFuncionario = new JTextField();
    private JTextField txtCargo = new JTextField();
    private JTextField txtNome = new JTextField();
    private JTextField txtSobrenome = new JTextField();
    private JTextField txtEndereco = new JTextField();
    private JTextField txtTelefone = new JTextField();
    private JTextField txtSalario = new JTextField();
    private JButton btnAdicionar = new JButton("Adicionar");
    private JButton btnAlterar = new JButton("Alterar");
    private JButton btnRemover = new JButton("Remover");
    private JButton btnConsultar = new JButton("Consultar");
    private JButton btnVoltar = new JButton("Voltar");

    DefaultTableModel modelo = new DefaultTableModel();
    JTable tabela = new JTable(modelo);

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);
    private Font fonteLabel = new Font("Arial", Font.BOLD, 15);

    ControlFuncionario control = new ControlFuncionario();

    public TelaFuncionarios(){
        setTitle("Tela Funcionarios - PratoFácil");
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

        JLabel lblCodFuncionario = new JLabel("Cód. Funcionário");
        lblCodFuncionario.setBounds(50, 30, 150, 25);
        lblCodFuncionario.setFont(fonteLabel);
        add(lblCodFuncionario);

        txtCodFuncionario.setBounds(220, 30, 420, 25);
        txtCodFuncionario.setFont(fontePadrao);
        add(txtCodFuncionario);

        JLabel lblCargo = new JLabel("Cargo");
        lblCargo.setBounds(50, 60, 150, 25);
        lblCargo.setFont(fonteLabel);
        add(lblCargo);

        txtCargo.setBounds(220, 60, 420, 25);
        txtCargo.setFont(fontePadrao);
        add(txtCargo);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(50, 90, 150, 25);
        lblNome.setFont(fonteLabel);
        add(lblNome);

        txtNome.setBounds(220, 90, 420, 25);
        txtNome.setFont(fontePadrao);
        add(txtNome);

        JLabel lblSobrenome = new JLabel("Sobrenome");
        lblSobrenome.setBounds(50, 120, 150, 25);
        lblSobrenome.setFont(fonteLabel);
        add(lblSobrenome);

        txtSobrenome.setBounds(220, 120, 420, 25);
        txtSobrenome.setFont(fontePadrao);
        add(txtSobrenome);

        JLabel lblEndereco = new JLabel("Endereço");
        lblEndereco.setBounds(50, 150, 150, 25);
        lblEndereco.setFont(fonteLabel);
        add(lblEndereco);

        txtEndereco.setBounds(220, 150, 420, 25);
        txtEndereco.setFont(fontePadrao);
        add(txtEndereco);

        JLabel lblTelefone = new JLabel("Telefone");
        lblTelefone.setBounds(50, 180, 150, 25);
        lblTelefone.setFont(fonteLabel);
        add(lblTelefone);

        txtTelefone.setBounds(220, 180, 420, 25);
        txtTelefone.setFont(fontePadrao);
        add(txtTelefone);

        JLabel lblSalario = new JLabel("Salário");
        lblSalario.setBounds(50, 210, 150, 25);
        lblSalario.setFont(fonteLabel);
        add(lblSalario);

        txtSalario.setBounds(220, 210, 420, 25);
        txtSalario.setFont(fontePadrao);
        add(txtSalario);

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

        btnVoltar.setBounds(5, 5, 100, 25);
        add(btnVoltar);

    }

    private void eventos(){
        btnVoltar.addActionListener(e -> { new TelaGerente().setVisible(true); dispose(); });

        btnAdicionar.addActionListener(e -> adicionar());

        btnAlterar.addActionListener(e -> alterar());

        btnRemover.addActionListener(e -> remover());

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

        txtCodFuncionario.setText(valorSeguro(modelo.getValueAt(linhaModelo, 0)));
        txtCargo.setText(valorSeguro(modelo.getValueAt(linhaModelo, 1)));
        txtNome.setText(valorSeguro(modelo.getValueAt(linhaModelo, 2)));
        txtSobrenome.setText(valorSeguro(modelo.getValueAt(linhaModelo, 3)));
        txtEndereco.setText(valorSeguro(modelo.getValueAt(linhaModelo, 4)));
        txtTelefone.setText(valorSeguro(modelo.getValueAt(linhaModelo, 5)));
        txtSalario.setText(valorSeguro(modelo.getValueAt(linhaModelo, 6)));
    }

    private void adicionar(){
        try {
            String cargo = txtCargo.getText();
            String nome = txtNome.getText();
            String sobrenome = txtSobrenome.getText();
            String endereco = txtEndereco.getText();
            String telefone = txtTelefone.getText();
            String salario = txtSalario.getText();
            control.salvar(cargo, nome, sobrenome, endereco, telefone, salario);
            JOptionPane.showMessageDialog(null, "Funcionário adicionado com sucesso!");
            limparCampos();
            carregarTabela();
        } catch(SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ao adicionar o funcionário: " + erro.getMessage());
        }
    }

    private void remover(){
        try {
            String id_funcionario = txtCodFuncionario.getText();
            control.excluir(id_funcionario);
            JOptionPane.showMessageDialog(null, "Funcionario removido com sucesso!");
            limparCampos();
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao remover o funcionario: " + erro.getMessage());
        }
    }

    private void alterar(){
        try {
            String id_funcionario = txtCodFuncionario.getText();
            String cargo = txtCargo.getText();
            String nome = txtNome.getText();
            String sobrenome = txtSobrenome.getText();
            String endereco = txtEndereco.getText();
            String telefone = txtTelefone.getText();
            String salario = txtSalario.getText();
            control.atualizar(id_funcionario, cargo, nome, sobrenome, endereco, telefone, salario);
            JOptionPane.showMessageDialog(null, "Funcionario alterado com sucesso!");
            limparCampos();
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao alterar o funcionário: " + erro.getMessage());
        }
    }

    private void criarTabela(){

        modelo.addColumn("ID");
        modelo.addColumn("CARGO");
        modelo.addColumn("NOME");
        modelo.addColumn("SOBRENOME");
        modelo.addColumn("ENDEREÇO");
        modelo.addColumn("TELEFONE");
        modelo.addColumn("SALARIO");

        JScrollPane painel = new JScrollPane(tabela);
        painel.setBounds(50, 250, 590, 270);
        add(painel);
    }

    private void carregarTabela(){
        try{
            modelo.setRowCount(0);
            ArrayList<ModelFuncionario> lista = control.listar();
            for(ModelFuncionario c : lista){
                modelo.addRow(new Object[]{c.getId_Funcionario(), c.getCargo(), c.getNome(), c.getSobrenome(), c.getEndereco(), c.getTelefone(), c.getSalario()});
            }
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, erro.getMessage());
        }
    }

    private void limparCampos(){

        txtCodFuncionario.setText("");
        txtCargo.setText("");
        txtNome.setText("");
        txtSobrenome.setText("");
        txtEndereco.setText("");
        txtTelefone.setText("");
        txtSalario.setText("");

    }

    private String valorSeguro(Object valor){
        return valor != null ? valor.toString() : "";
    }
}
