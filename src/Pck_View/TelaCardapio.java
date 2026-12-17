package Pck_View;

import PckControl.ControlCardapio;
import Pck_Model.ModelCardapio;
import Pck_Model.ModelCargo;
import Pck_Model.ModelEstoque;

import javax.naming.ldap.Control;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;

public class TelaCardapio extends JFrame {

    private JTextField txtIdProdCardapio = new JTextField();
    private JTextField txtNome = new JTextField();
    private JTextField txtPreco = new JTextField();
    private JButton btnAdicionar = new JButton("ADICIONAR");
    private JButton btnRemover = new JButton("REMOVER");
    private JButton btnAlterar = new JButton("ALTERAR");
    private JButton btnVoltar = new JButton("VOLTAR");

    DefaultTableModel modelo = new DefaultTableModel();
    JTable tabela = new JTable(modelo);

    ControlCardapio control = new ControlCardapio();

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);

    public TelaCardapio(){
        setTitle("Tela Cardapio - PratoFácil");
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

        JLabel lblMenuCardapio = new JLabel("CARDÁPIO");
        lblMenuCardapio.setBounds(280, 20, 200, 30);
        lblMenuCardapio.setFont(fontePadrao);
        add(lblMenuCardapio);

        JLabel lblIdProdCardapio = new JLabel("ID:");
        lblIdProdCardapio.setBounds(70, 70, 80, 30);
        lblIdProdCardapio.setFont(fontePadrao);
        add(lblIdProdCardapio);

        txtIdProdCardapio.setBounds(150, 70, 480, 30);
        txtIdProdCardapio.setFont(fontePadrao);
        add(txtIdProdCardapio);

        JLabel lblNome = new JLabel("NOME:");
        lblNome.setBounds(70, 115, 80, 30);
        lblNome.setFont(fontePadrao);
        add(lblNome);

        txtNome.setBounds(150, 115, 480, 30);
        txtNome.setFont(fontePadrao);
        add(txtNome);

        JLabel lblPreco = new JLabel("PREÇO:");
        lblPreco.setBounds(70, 160, 80, 30);
        lblPreco.setFont(fontePadrao);
        add(lblPreco);

        txtPreco.setBounds(150, 160, 480, 30);
        txtPreco.setFont(fontePadrao);
        add(txtPreco);

        btnAdicionar.setBounds(70, 215, 150, 40);
        btnAdicionar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnAdicionar);

        btnRemover.setBounds(275, 215, 150, 40);
        btnRemover.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnRemover);

        btnAlterar.setBounds(480, 215, 150, 40);
        btnAlterar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnAlterar);

        btnVoltar.setBounds(250, 600, 200, 50);
        btnVoltar.setFont(fontePadrao);
        add(btnVoltar);
    }

    private void eventos(){
        btnVoltar.addActionListener(e -> { new TelaGerente().setVisible(true); dispose(); });

        btnAdicionar.addActionListener(e -> adicionar());

        btnAlterar.addActionListener(e -> alterar());

        btnRemover.addActionListener(e -> remover());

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

        txtIdProdCardapio.setText(valorSeguro(modelo.getValueAt(linhaModelo, 0)));
        txtNome.setText(valorSeguro(modelo.getValueAt(linhaModelo, 1)));
        txtPreco.setText(valorSeguro(modelo.getValueAt(linhaModelo, 2)));
    }

    private String valorSeguro(Object valor){
        return valor != null ? valor.toString() : "";
    }

    private void adicionar(){
        try {
            String nome = txtNome.getText();
            String preco = txtPreco.getText();
            control.salvar(nome, preco);
            limparCampos();
            JOptionPane.showMessageDialog(null, "Produto adicionado com sucesso!");
            carregarTabela();
        } catch(SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ao adicionar o produto: " + erro.getMessage());
        }
    }

    private void alterar(){
        try {
            String id = txtIdProdCardapio.getText();
            String nome = txtNome.getText();
            String preco = txtPreco.getText();
            control.atualizar(id, nome, preco);
            limparCampos();
            JOptionPane.showMessageDialog(null, "Produto alterado com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao alterar o produto: " + erro.getMessage());
        }
    }

    private void remover(){
        try {
            String id_produto = txtIdProdCardapio.getText();
            control.excluir(id_produto);
            limparCampos();
            JOptionPane.showMessageDialog(null, "Produto removido com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao remover o produto: " + erro.getMessage());
        }
    }

    private void criarTabela(){
        modelo.addColumn("ID");
        modelo.addColumn("NOME");
        modelo.addColumn("PRECO");

        JScrollPane painel = new JScrollPane(tabela);
        painel.setBounds(70, 280, 560, 300);
        add(painel);
    }

    private void carregarTabela(){
        try{
            modelo.setRowCount(0);
            ArrayList<ModelCardapio> lista = control.listar();
            for(ModelCardapio c : lista){
                modelo.addRow(new Object[]{c.getId_Prod_Cardapio(), c.getNome(), c.getPreco()});
            }
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, erro.getMessage());
        }
    }

    private void limparCampos(){

        txtIdProdCardapio.setText("");
        txtNome.setText("");
        txtPreco.setText("");

    }

}