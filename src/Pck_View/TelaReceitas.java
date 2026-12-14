package Pck_View;

import PckControl.*;
import Pck_Model.*;

import javax.naming.ldap.Control;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TelaReceitas extends JFrame {



    private DefaultTableModel modelo = new DefaultTableModel();
    private JTable tabela = new JTable(modelo);

    private JTextField txtIdIngrediente = new JTextField();
    private JTextField txtQtdNecessaria = new JTextField();
    private JButton btnAdicionar = new JButton("ADICIONAR");
    private JButton btnRemoverPorCardapio = new JButton("DEL. (CARDAPIO)");
    private JButton btnRemover = new JButton("DEL. (ID)");
    private JButton btnVoltar = new JButton("VOLTAR");

    private DefaultComboBoxModel<ModelEstoque> comboEstoque = new DefaultComboBoxModel<>();
    private JComboBox<ModelEstoque> comboProdutosEstoque = new JComboBox<>(comboEstoque);
    private DefaultComboBoxModel<ModelCardapio> comboCardapio = new DefaultComboBoxModel<>();
    private JComboBox<ModelCardapio> comboProdutosCardapio = new JComboBox<>(comboCardapio);

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);
    Font fonteTitulo = new Font("Arial", Font.BOLD, 22);

    ControlIngrediente control = new ControlIngrediente();

    public TelaReceitas(){
        setTitle("Tela Receitas - PratoFácil");
        setSize(700, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        criarCampos();
        criarTabela();
        carregarTabela();
        eventos();
        carregarEstoque();
        carregarCardapio();
    }

    private void criarCampos(){

        JLabel lblTitulo = new JLabel("RECEITAS", JLabel.CENTER);
        lblTitulo.setBounds(50, 20, 600, 30);
        lblTitulo.setFont(fonteTitulo);
        add(lblTitulo);

        JLabel lblIdIngrediente = new JLabel("ID Ingrediente:");
        lblIdIngrediente.setBounds(50, 65, 120, 20);
        add(lblIdIngrediente);

        txtIdIngrediente.setBounds(50, 85, 120, 25);
        add(txtIdIngrediente);

        JLabel lblQtdNecessaria = new JLabel("Quantidade Necessaria:");
        lblQtdNecessaria.setBounds(180, 65, 180, 20);
        add(lblQtdNecessaria);

        txtQtdNecessaria.setBounds(180, 85, 180, 25);
        add(txtQtdNecessaria);

        JLabel lblProdutoEstoque = new JLabel("Produto do Estoque");
        lblProdutoEstoque.setBounds(370, 65, 150, 20);
        add(lblProdutoEstoque);

        comboProdutosEstoque.setBounds(370, 85, 150, 20);
        comboProdutosEstoque.setFont(fontePadrao);
        add(comboProdutosEstoque);

        JLabel lblProdutoCardapio = new JLabel("Produto do Cardapio");
        lblProdutoCardapio.setBounds(530, 65, 120, 20);
        add(lblProdutoCardapio);

        comboProdutosCardapio.setBounds(530, 85, 150, 20);
        comboProdutosCardapio.setFont(fontePadrao);
        add(comboProdutosCardapio);

        btnAdicionar.setBounds(50, 580, 180, 45);
        btnAdicionar.setFont(fontePadrao);
        add(btnAdicionar);

        btnRemoverPorCardapio.setBounds(260, 580, 180, 45);
        btnRemoverPorCardapio.setFont(fontePadrao);
        add(btnRemoverPorCardapio);

        btnRemover.setBounds(470, 580, 180, 45);
        btnRemover.setFont(fontePadrao);
        add(btnRemover);

        btnVoltar.setBounds(20, 20, 100, 30);
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 12));
        add(btnVoltar);

    }

    private void eventos(){
        btnVoltar.addActionListener(e -> { new TelaGerente().setVisible(true); dispose(); });

        btnAdicionar.addActionListener(e -> adicionar());

        btnRemoverPorCardapio.addActionListener(e -> removerCardapio());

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

        txtIdIngrediente.setText(valorSeguro(modelo.getValueAt(linhaModelo, 0)));
        txtQtdNecessaria.setText(valorSeguro(modelo.getValueAt(linhaModelo, 1)));
        // Futuramente a ser adicionado funçao de puxar o produto pela combobox.
    }

    private String valorSeguro(Object valor){
        return valor != null ? valor.toString() : "";
    }

    private void adicionar(){
        try {
            String qtd_necessaria = txtQtdNecessaria.getText();
            String id_produto = retornarIdProduto();
            String id_prod_cardapio = retornarIdProdCardapio();
            control.salvar(qtd_necessaria, id_produto, id_prod_cardapio);
            JOptionPane.showMessageDialog(null, "Ingrediente adicionado com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao adicionar o ingrediente: " + erro.getMessage());
        }
    }

    private void remover(){
        try {
            String id_ingrediente = txtIdIngrediente.getText();
            control.excluir(id_ingrediente);
            JOptionPane.showMessageDialog(null, "Ingrediente removido com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao remover o ingrediente!: " + erro.getMessage());
        }
    }

    private void removerCardapio(){
        try {
            String id_ingrediente = retornarIdProdCardapio();
            control.excluirPorCardapio(id_ingrediente);
            JOptionPane.showMessageDialog(null, "Ingrediente removido com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao remover o ingrediente!: " + erro.getMessage());
        }
    }

    private void alterar(){
        try {
            String id_ingrediente = txtIdIngrediente.getText();
            String qtd_necessaria = txtQtdNecessaria.getText();
            String id_produto = retornarIdProduto();
            String id_prod_cardapio = retornarIdProdCardapio();
            control.atualizar(id_ingrediente, qtd_necessaria, id_produto, id_prod_cardapio);
            JOptionPane.showMessageDialog(null, "Ingrediente alterado com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao alterar o ingrediente: " + erro.getMessage());
        }
    }

    private void criarTabela(){

        modelo.addColumn("ID RECEITA");
        modelo.addColumn("QTD NECESSARIA");
        modelo.addColumn("ID PRODUTO");
        modelo.addColumn("ID CARDAPIO");

        JScrollPane painel = new JScrollPane(tabela);
        painel.setBounds(50, 125, 600, 435);
        add(painel);
    }

    private void carregarTabela(){
        try{
            modelo.setRowCount(0);
            ArrayList<Model_Ingrediente> lista = control.listar();
            for(Model_Ingrediente c : lista){
                modelo.addRow(new Object[]{c.getId_Receita(), c.getQtd_Necessaria(), c.getId_Produto(), c.getId_Prod_Cardapio()});
            }
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, erro.getMessage());
        }
    }

    private void carregarEstoque(){
        try {
            ControlEstoque controlEst = new ControlEstoque();
            ArrayList<ModelEstoque> listaProdutos = controlEst.listar();
            for(ModelEstoque item : listaProdutos){
                comboEstoque.addElement(item);
            }
        } catch(Exception erro){
            erro.printStackTrace();
        }
    }

    private void carregarCardapio(){
        try {
            ControlCardapio controlCard = new ControlCardapio();
            ArrayList<ModelCardapio> listaProdutos = controlCard.listar();
            for(ModelCardapio item : listaProdutos){
                comboCardapio.addElement(item);
            }
        } catch(Exception erro){
            erro.printStackTrace();
        }
    }

    private String retornarIdProduto(){
        try {
            ControlEstoque controlEst = new ControlEstoque();
            String produtoSelecionado = comboProdutosEstoque.getSelectedItem().toString();
            ModelEstoque resultado = controlEst.consultar(produtoSelecionado);
            int id_produto = resultado.getId_Produto();
            return Integer.toString(id_produto);
        } catch (Exception erro) {
            erro.printStackTrace();
            return null;
        }
    }

    private String retornarIdProdCardapio(){
        try {
            ControlCardapio controlCard = new ControlCardapio();
            String produtoSelecionado = comboProdutosCardapio.getSelectedItem().toString();
            ModelCardapio resultado = controlCard.consultar(produtoSelecionado);
            int id_prod_cardapio = resultado.getId_Prod_Cardapio();
            return Integer.toString(id_prod_cardapio);
        } catch (Exception erro) {
            erro.printStackTrace();
            return null;
        }
    }
}
