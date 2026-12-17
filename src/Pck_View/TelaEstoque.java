package Pck_View;

import PckControl.ControlEstoque;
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

public class TelaEstoque extends JFrame {

    private JTextField txtIdProduto = new JTextField();
    private JTextField txtNome = new JTextField();
    private JTextField txtCategoria = new JTextField();
    private JTextField txtQuantidade = new JTextField();
    private JButton btnAdicionar = new JButton("ADICIONAR");
    private JButton btnAlterar = new JButton("ALTERAR");
    private JButton btnRemover = new JButton("REMOVER");
    private JButton btnVoltar = new JButton("VOLTAR");

    DefaultTableModel modelo = new DefaultTableModel();
    JTable tabela = new JTable(modelo);

    Font fontePadrao = new Font("Arial", Font.BOLD, 18);
    Font fonteTitulo = new Font("Arial", Font.BOLD, 22);

    ControlEstoque control = new ControlEstoque();

    public TelaEstoque(){
        setTitle("Tela Cargos - PratoFácil");
        setSize(700, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        criarCampos();
        criarTabela();
        eventos();
        carregarTabela();
    }

    private void criarCampos(){
        JLabel lblTitulo = new JLabel("ESTOQUE", JLabel.CENTER);
        lblTitulo.setBounds(50, 20, 600, 30);
        lblTitulo.setFont(fonteTitulo);
        add(lblTitulo);

        JLabel lblIdProduto = new JLabel("ID Produto:");
        lblIdProduto.setBounds(50, 65, 120, 20);
        add(lblIdProduto);

        txtIdProduto.setBounds(50, 85, 120, 25);
        add(txtIdProduto);

        JLabel lblNome = new JLabel("Nome Produto:");
        lblNome.setBounds(180, 65, 180, 20);
        add(lblNome);

        txtNome.setBounds(180, 85, 180, 25);
        add(txtNome);

        JLabel lblCategoria = new JLabel("Categoria:");
        lblCategoria.setBounds(370, 65, 150, 20);
        add(lblCategoria);

        txtCategoria.setBounds(370, 85, 150, 25);
        add(txtCategoria);

        JLabel lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setBounds(530, 65, 120, 20);
        add(lblQuantidade);

        txtQuantidade.setBounds(530, 85, 120, 25);
        add(txtQuantidade);

        btnAdicionar.setBounds(50, 580, 180, 45);
        btnAdicionar.setFont(fontePadrao);
        add(btnAdicionar);

        btnAlterar.setBounds(260, 580, 180, 45);
        btnAlterar.setFont(fontePadrao);
        add(btnAlterar);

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

        txtIdProduto.setText(valorSeguro(modelo.getValueAt(linhaModelo, 0)));
        txtNome.setText(valorSeguro(modelo.getValueAt(linhaModelo, 1)));
        txtCategoria.setText(valorSeguro(modelo.getValueAt(linhaModelo, 2)));
        txtQuantidade.setText(valorSeguro(modelo.getValueAt(linhaModelo, 3)));
    }

    private String valorSeguro(Object valor){
        return valor != null ? valor.toString() : "";
    }

    private void adicionar(){
        try {
            String nome = txtNome.getText();
            String categoria = txtCategoria.getText();
            String quantidade = txtQuantidade.getText();
            control.salvar(nome, categoria, quantidade);
            JOptionPane.showMessageDialog(null, "Produto adicionado com sucesso!");
            limparCampos();
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao adicionar o produto: " + erro.getMessage());
        }
    }

    private void remover(){
        try {
            String id_produto = txtIdProduto.getText();
            control.excluir(id_produto);
            JOptionPane.showMessageDialog(null, "Produto removido com sucesso!");
            limparCampos();
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao remover o produto: " + erro.getMessage());
        }
    }

    private void alterar(){
        try {
            String id = txtIdProduto.getText();
            String nome = txtNome.getText();
            String categoria = txtCategoria.getText();
            String quantidade = txtQuantidade.getText();
            control.atualizar(id, nome, categoria, quantidade);
            JOptionPane.showMessageDialog(null, "Produto alterado com sucesso!");
            limparCampos();
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao alterar o produto: " + erro.getMessage());
        }
    }

    private void criarTabela(){
        modelo.addColumn("ID");
        modelo.addColumn("NOME");
        modelo.addColumn("CATEGORIA");
        modelo.addColumn("QUANTIDADE");

        JScrollPane painel = new JScrollPane(tabela);
        painel.setBounds(50, 125, 600, 435);
        add(painel);
    }

    private void carregarTabela(){
        try{
            modelo.setRowCount(0);
            ArrayList<ModelEstoque> lista = control.listar();
            for(ModelEstoque c : lista){
                modelo.addRow(new Object[]{c.getId_Produto(), c.getNome_Produto(), c.getCategoria_Produto(), c.getQuantidade()});
            }
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, erro.getMessage());
        }
    }

    private void limparCampos(){

        txtIdProduto.setText("");
        txtNome.setText("");
        txtCategoria.setText("");
        txtQuantidade.setText("");

    }

}
