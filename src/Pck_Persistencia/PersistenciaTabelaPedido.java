package Pck_Persistencia;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ModelPedido;
import Pck_Model.ModelTabelaPedido;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PersistenciaTabelaPedido {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public ArrayList<ModelTabelaPedido> listarTabelaCozinha() throws SQLException {
        ArrayList<ModelTabelaPedido> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_TABELA_COZINHA()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            ModelTabelaPedido objTabela = new ModelTabelaPedido();
            objTabela.setNome(oResultSet.getString("nome"));
            objTabela.setQuantidade(oResultSet.getInt("quantidade"));
            objTabela.setId_Pedido(oResultSet.getInt("id_pedido"));
            objTabela.setStatus_Pedido(oResultSet.getString("status_pedido"));
            lista.add(objTabela);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }

    public ArrayList<ModelTabelaPedido> listarTabelaCaixa() throws SQLException {
        ArrayList<ModelTabelaPedido> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_TABELA_CAIXA()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            ModelTabelaPedido objTabela = new ModelTabelaPedido();
            objTabela.setId_Pedido(oResultSet.getInt("id_pedido"));
            objTabela.setNome(oResultSet.getString("nome"));
            objTabela.setQuantidade(oResultSet.getInt("quantidade"));
            objTabela.setId_Mesa(oResultSet.getInt("id_mesa"));
            objTabela.setHora_Inicio(oResultSet.getString("hora_inicio"));
            objTabela.setHora_Fim(oResultSet.getString("hora_fim"));
            objTabela.setStatus_Pedido(oResultSet.getString("status_pedido"));
            objTabela.setStatus_pagamento(oResultSet.getString("status_pagamento"));
            lista.add(objTabela);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }

}
