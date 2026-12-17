package Pck_View;

import PckControl.ControlPedido;
import PckControl.ControlTabelaPedido;
import Pck_Model.ModelCargo;
import Pck_Model.ModelTabelaPedido;

import javax.naming.ldap.Control;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;

public class TelaCozinha extends JFrame {

    private JButton btnSairCozinha = new JButton("SAIR");
    private JButton btnProntoCozinha = new JButton("PRONTO");
    private JTextField txtPedidoCozinha = new JTextField();

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);
    private Font fonteLabel = new Font("Arial", Font.BOLD, 15);

    DefaultTableModel modelo = new DefaultTableModel();
    JTable tabela = new JTable(modelo);

    ControlTabelaPedido controlTabela = new ControlTabelaPedido();
    ControlPedido controlPedido = new ControlPedido();

    public TelaCozinha(){
        setTitle("Tela Cozinha - PratoFácil");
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

        JLabel tstCozinha = new JLabel("Logado como COZINHA");
        tstCozinha.setFont(fontePadrao);
        add(tstCozinha);

        btnSairCozinha.setBounds(240, 580, 200, 50);
        btnSairCozinha.setFont(fontePadrao);
        add(btnSairCozinha);

        btnProntoCozinha.setBounds(240, 500, 200, 50);
        btnProntoCozinha.setFont(fontePadrao);
        add(btnProntoCozinha);

        JLabel lblPedidoCozinha = new JLabel("NUMERO DO PEDIDO");
        lblPedidoCozinha.setBounds(225, 425, 250, 50);
        lblPedidoCozinha.setFont(fontePadrao);
        add(lblPedidoCozinha);

        txtPedidoCozinha.setBounds(425, 425, 50, 50);
        txtPedidoCozinha.setFont(fontePadrao);
        add(txtPedidoCozinha);

    }

    private void eventos(){
        btnSairCozinha.addActionListener(e -> { new TelaLogin().setVisible(true); dispose(); });

        btnProntoCozinha.addActionListener(e -> concluirPreparo());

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

        txtPedidoCozinha.setText(valorSeguro(modelo.getValueAt(linhaModelo, 1)));
    }

    private String valorSeguro(Object valor){
        return valor != null ? valor.toString() : "";
    }

    private void criarTabela(){

        modelo.addColumn("NOME");
        modelo.addColumn("QUANTIDADE");
        modelo.addColumn("ID PEDIDO");
        modelo.addColumn("STATUS");

        JScrollPane painel = new JScrollPane(tabela);
        painel.setBounds(50, 20, 580, 400);
        add(painel);
    }

    private void carregarTabela(){
        try{
            modelo.setRowCount(0);
            ArrayList<ModelTabelaPedido> lista = controlTabela.listarCozinha();
            for(ModelTabelaPedido c : lista){
                modelo.addRow(new Object[]{c.getNome(), c.getQuantidade(), c.getId_Pedido(), c.getStatus_Pedido()});
            }
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, erro.getMessage());
        }
    }

    private void concluirPreparo(){
        try {
            String id_pedido = txtPedidoCozinha.getText();
            controlPedido.atualizarStatus(id_pedido, "Pronto");
            limparCampos();
            JOptionPane.showMessageDialog(null, "Status alterado com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao alterar status: " + erro.getMessage());
        }
    }

    private void limparCampos(){

        txtPedidoCozinha.setText("");

    }

}