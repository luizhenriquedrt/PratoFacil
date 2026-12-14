package PckControl;

import java.sql.SQLException;
import java.util.ArrayList;

import Pck_Model.ModelPedido;
import Pck_Persistencia.PersistenciaPedido;

public class ControlPedido {

    PersistenciaPedido oPersistencia = new PersistenciaPedido();

    public String registrar(String id_mesa) throws Exception {
        ModelPedido objPedido = new ModelPedido();
        objPedido.setId_Mesa(Integer.parseInt(id_mesa));
        return Integer.toString(oPersistencia.inserirPedido(objPedido));
    }

    public void atualizarStatus(String id_pedido, String status) throws Exception{
        ModelPedido objPedido = new ModelPedido();
        objPedido.setId_Pedido(Integer.parseInt(id_pedido));
        objPedido.setStatus_Pedido(status);
        oPersistencia.concluirPreparo(objPedido);
    }

    public void atualizarPagamento(String id_pedido, String status) throws Exception{
        ModelPedido objPedido = new ModelPedido();
        objPedido.setId_Pedido(Integer.parseInt(id_pedido));
        objPedido.setStatus_pagamento(status);
        oPersistencia.atualizarPagamento(objPedido);
    }

    public void excluir(String codigo) throws SQLException {
        oPersistencia.excluirPedido(Integer.parseInt(codigo));
    }

    public ModelPedido verificarStatus(String codigo) throws Exception {
        return oPersistencia.verificarStatus(Integer.parseInt(codigo));
    }

    public ArrayList<ModelPedido> listar() throws Exception {
        return oPersistencia.listarPedido();
    }

}