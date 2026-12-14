package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ModelCardapio;
import Pck_Model.Model_Item_Pedido;

public class PersistenciaItemPedido {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public void inserirItemPedido(Model_Item_Pedido objItemPedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_INS_ITEM_PEDIDO(?,?,?)}");
        oCall.setInt(1, objItemPedido.getQuantidade());
        oCall.setInt(2, objItemPedido.getId_Pedido());
        oCall.setInt(3, objItemPedido.getId_Prod_Cardapio());
        oCall.execute();
        oCall.close();
    }

    public void atualizarItemPedido(Model_Item_Pedido objItemPedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_ITEM_PEDIDO(?,?,?,?)}");
        oCall.setInt(1, objItemPedido.getId_Item());
        oCall.setInt(2, objItemPedido.getQuantidade());
        oCall.setInt(3, objItemPedido.getId_Pedido());
        oCall.setInt(4, objItemPedido.getId_Prod_Cardapio());
        oCall.execute();
        oCall.close();
    }

    public void excluirItemPedido(int id_pedido) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_ITEM_PEDIDO(?)}");
        oCall.setInt(1, id_pedido);
        oCall.execute();
        oCall.close();
    }

    public ArrayList<Model_Item_Pedido> listarItemPedido() throws SQLException {
        ArrayList<Model_Item_Pedido> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_ITEM_PEDIDO()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            Model_Item_Pedido objItemPedido = new Model_Item_Pedido();
            objItemPedido.setId_Item(oResultSet.getInt("id_item"));
            objItemPedido.setQuantidade(oResultSet.getInt("quantidade"));
            objItemPedido.setId_Pedido(oResultSet.getInt("id_pedido"));
            objItemPedido.setId_Prod_Cardapio(oResultSet.getInt("id_prod_cardapio"));
            lista.add(objItemPedido);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }
}