package Pck_View;

import PckControl.*;
import Pck_Model.ModelCardapio;
import Pck_Model.ModelCargo;
import Pck_Model.ModelPedido;
import Pck_Model.ModelTabelaPedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TelaCaixa extends JFrame {

    private JTextField txtQuantidade = new JTextField("1");
    private JTextField txtNumPedido = new JTextField();
    private JTextField txtNumMesa = new JTextField();
    private JButton btnRegistrar = new JButton("Registrar");
    private JButton btnConcluir = new JButton("Concluir");
    private JButton btnCancelar = new JButton("Cancelar");
    private JButton btnPagamento = new JButton("Pagamento");
    private JButton btnSairInferior = new JButton("SAIR");

    private DefaultComboBoxModel<ModelCardapio> comboCardapio = new DefaultComboBoxModel<>();
    private JComboBox<ModelCardapio> comboProdutosCardapio = new JComboBox(comboCardapio);

    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);
    private Font fonteLabel = new Font("Arial", Font.BOLD, 15);

    DefaultTableModel modelo = new DefaultTableModel();
    JTable tabela = new JTable(modelo);

    ControlPedido controlPedido = new ControlPedido();
    ControlItemPedido controlItemPedido = new ControlItemPedido();
    ControlTabelaPedido controlTabela = new ControlTabelaPedido();
    ControlEstoque controlEstoque = new ControlEstoque();

    public TelaCaixa(){
        setTitle("Tela Caixa - PratoFácil");
        setSize(700, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        criarCampos();
        carregarCardapio();
        criarTabela();
        carregarTabela();
        eventos();
    }

    private void criarCampos(){

        JLabel lblItensPedido = new JLabel("Item");
        lblItensPedido.setBounds(50, 40, 150, 25);
        lblItensPedido.setFont(fonteLabel);
        add(lblItensPedido);

        comboProdutosCardapio.setBounds(220, 40, 210, 25);
        comboProdutosCardapio.setFont(fontePadrao);
        add(comboProdutosCardapio);

        JLabel lblQuantidade = new JLabel("Qtd");
        lblQuantidade.setBounds(445, 40, 40, 25);
        lblQuantidade.setFont(fonteLabel);
        add(lblQuantidade);

        txtQuantidade.setBounds(490, 40, 150, 25); // Caixa menor para digitar o número
        txtQuantidade.setFont(fontePadrao);
        add(txtQuantidade);

        JLabel lblNumPedido = new JLabel("N° Pedido");
        lblNumPedido.setBounds(50, 75, 150, 25);
        lblNumPedido.setFont(fonteLabel);
        add(lblNumPedido);

        txtNumPedido.setBounds(220, 75, 420, 25);
        txtNumPedido.setFont(fontePadrao);
        add(txtNumPedido);

        JLabel lblNumMesa = new JLabel("N° Mesa");
        lblNumMesa.setBounds(50, 110, 150, 25);
        lblNumMesa.setFont(fonteLabel);
        add(lblNumMesa);

        txtNumMesa.setBounds(220, 110, 420, 25);
        txtNumMesa.setFont(fontePadrao);
        add(txtNumMesa);

        btnRegistrar.setBounds(55, 150, 125, 35);
        btnRegistrar.setFont(fontePadrao);
        add(btnRegistrar);

        btnConcluir.setBounds(190, 150, 125, 35);
        btnConcluir.setFont(fontePadrao);
        add(btnConcluir);

        btnCancelar.setBounds(325, 150, 125, 35);
        btnCancelar.setFont(fontePadrao);
        add(btnCancelar);

        btnPagamento.setBounds(460, 150, 150, 35);
        btnPagamento.setFont(fontePadrao);
        add(btnPagamento);

        btnSairInferior.setBounds(210, 605, 280, 40);
        btnSairInferior.setFont(fontePadrao);
        add(btnSairInferior);
    }

    private void eventos(){
        btnSairInferior.addActionListener(e -> { new TelaLogin().setVisible(true); dispose(); });

        btnRegistrar.addActionListener(e -> registrarPedido());

        btnConcluir.addActionListener(e -> concluirPedido());

        btnCancelar.addActionListener(e -> cancelarPedido());

        btnPagamento.addActionListener(e -> alterarPagamento());
    }

    private void registrarPedido(){
        if(!txtNumPedido.getText().isEmpty()){
            try {
                String id_pedido = txtNumPedido.getText();
                String quantidade = txtQuantidade.getText();
                String id_prod_cardapio = retornarIdProdCardapio();
                controlItemPedido.registrar(quantidade, id_pedido, id_prod_cardapio);
                carregarTabela();
                JOptionPane.showMessageDialog(null, "Item anexado ao pedido com sucesso!");
            } catch(SQLException erro){
                JOptionPane.showMessageDialog(null, "Erro ao anexar o item: " + erro.getMessage());
            }
        } else {
            try {
                String quantidade = txtQuantidade.getText();
                String id_pedido_gerado = controlPedido.registrar(txtNumMesa.getText()); // Cria o pedido na tabela PEDIDO e retorna seu ID gerado
                String id_prod_cardapio = retornarIdProdCardapio();
                controlItemPedido.registrar(quantidade, id_pedido_gerado, id_prod_cardapio);
                carregarTabela();
                JOptionPane.showMessageDialog(null, "Pedido registrado com sucesso!");
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(null, "Erro ao registrar o pedido: " + erro.getMessage());
            }
        }
    }

    private void concluirPedido(){
        try{
            if(verificarRequisitos()){
                String id_pedido = txtNumPedido.getText();
                controlItemPedido.excluir(id_pedido);
                controlPedido.excluir(id_pedido);
                JOptionPane.showMessageDialog(null, "Pedido concluido com sucesso!");
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(null,"Falha ao concluir o pedido: Verifique se ele está pronto ou foi pago!");
            }
        } catch (Exception erro){
            erro.printStackTrace();
        }
    }

    private boolean verificarRequisitos(){
        try{
            String id_pedido = txtNumPedido.getText();
            ModelPedido pedido = controlPedido.verificarStatus(id_pedido);
            String status_pedido = pedido.getStatus_Pedido();
            String status_pagamento = pedido.getStatus_pagamento();
            if(status_pedido.equals("Pronto") && status_pagamento.equals("Pago")){
                return true;
            } else {
                return false;
            }
        } catch(Exception erro){
            erro.printStackTrace();
            return false;
        }
    }

    private void cancelarPedido(){
        try {
            String id_pedido = txtNumPedido.getText();
            controlItemPedido.excluir(id_pedido);
            controlPedido.excluir(id_pedido);
            JOptionPane.showMessageDialog(null, "Pedido cancelado com sucesso! Removendo todos os itens...");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao cancelar o pedido: " + erro.getMessage());
        }
    }

    private void alterarPagamento(){
        try {
            String id_pedido = txtNumPedido.getText();
            controlPedido.atualizarPagamento(id_pedido, "Pago");
            JOptionPane.showMessageDialog(null, "Pagamento concluído com sucesso!");
            carregarTabela();
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao concluir o pagamento: " + erro.getMessage());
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

    private void criarTabela(){

        modelo.addColumn("NOME");
        modelo.addColumn("QUANTIDADE");
        modelo.addColumn("ID PEDIDO");
        modelo.addColumn("ID MESA");
        modelo.addColumn("HORA INICIO");
        modelo.addColumn("HORA FIM");
        modelo.addColumn("STATUS");
        modelo.addColumn("PAGAMENTO");

        JScrollPane painel = new JScrollPane(tabela);
        painel.setBounds(50, 205, 590, 380);
        add(painel);
    }

    private void carregarTabela(){
        try{
            modelo.setRowCount(0);
            ArrayList<ModelTabelaPedido> lista = controlTabela.listarCaixa();
            for(ModelTabelaPedido c : lista){
                modelo.addRow(new Object[]{c.getNome(), c.getQuantidade(), c.getId_Pedido(), c.getId_Mesa(), c.getHora_Inicio(), c.getHora_Fim(), c.getStatus_Pedido(), c.getStatus_pagamento()});
            }
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, erro.getMessage());
        }
    }




}
