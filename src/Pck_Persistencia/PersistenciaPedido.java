package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ModelPedido;

public class PersistenciaPedido {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public int inserirPedido(ModelPedido objPedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_INS_PEDIDO(?, ?)}");
        oCall.registerOutParameter(1, java.sql.Types.INTEGER);
        oCall.setInt(2, objPedido.getId_Mesa());
        oCall.execute();
        int id_Gerado = oCall.getInt(1);
        oCall.close();
        return id_Gerado;
    }

    public void atualizarPedido(ModelPedido objPedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_PEDIDO(?,?,?,?,?,?)}");
        oCall.setInt(1, objPedido.getId_Pedido());
        oCall.setInt(2, objPedido.getId_Mesa());
        oCall.setString(3, objPedido.getHora_Inicio());
        oCall.setString(4, objPedido.getHora_Fim());
        oCall.setString(5, objPedido.getStatus_Pedido());
        oCall.setString(6, objPedido.getStatus_pagamento());
        oCall.execute();
        oCall.close();
    }

    public void concluirPreparo(ModelPedido objPedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_STATUSPEDIDO(?,?)}");
        oCall.setInt(1, objPedido.getId_Pedido());
        oCall.setString(2, objPedido.getStatus_Pedido());
        oCall.execute();
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_HORAFIM(?)}");
        oCall.setInt(1, objPedido.getId_Pedido());
        oCall.execute();
        oCall.close();
    }

    public void atualizarPagamento(ModelPedido objPedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_STATUSPAGAMENTO(?,?)}");
        oCall.setInt(1, objPedido.getId_Pedido());
        oCall.setString(2, objPedido.getStatus_pagamento());
        oCall.execute();
        oCall.close();
    }

    public void excluirPedido(int id_pedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_PEDIDO(?)}");
        oCall.setInt(1, id_pedido);
        oCall.execute();
        oCall.close();
    }

    public ModelPedido verificarStatus(int id_pedido) throws SQLException {
        ModelPedido objPedido = new ModelPedido();
        oCall = oConectar.conectar().prepareCall("{call PROC_VERIFICARSTATUS(?)}");
        oCall.setInt(1, id_pedido);
        oResultSet = oCall.executeQuery();
        if (oResultSet.next()) {
            objPedido.setStatus_Pedido(oResultSet.getString("status_pedido"));
            objPedido.setStatus_pagamento(oResultSet.getString("status_pagamento"));
        }
        oResultSet.close();
        oCall.close();
        return objPedido;
    }

    public ArrayList<ModelPedido> listarPedido() throws SQLException {
        ArrayList<ModelPedido> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_PEDIDO()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            ModelPedido objPedido = new ModelPedido();
            objPedido.setId_Pedido(oResultSet.getInt("id_pedido"));
            objPedido.setId_Mesa(oResultSet.getInt("id_mesa"));
            objPedido.setHora_Inicio(oResultSet.getString("hora_inicio"));
            objPedido.setHora_Fim(oResultSet.getString("hora_fim"));
            objPedido.setStatus_Pedido(oResultSet.getString("status_pedido"));
            objPedido.setStatus_pagamento(oResultSet.getString("status_pagamento"));
            lista.add(objPedido);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }

}