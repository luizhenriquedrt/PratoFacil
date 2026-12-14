package PckControl;

import java.sql.SQLException;
import java.util.ArrayList;

import Pck_Model.Model_Item_Pedido;
import Pck_Persistencia.PersistenciaItemPedido;

public class ControlItemPedido {

    PersistenciaItemPedido oPersistencia = new PersistenciaItemPedido();

    public void registrar(String quantidade, String id_pedido, String id_prod_cardapio) throws SQLException {
        Model_Item_Pedido objItemPedido = new Model_Item_Pedido();
        objItemPedido.setQuantidade(Integer.parseInt(quantidade));
        objItemPedido.setId_Pedido(Integer.parseInt(id_pedido));
        objItemPedido.setId_Prod_Cardapio(Integer.parseInt(id_prod_cardapio));
        oPersistencia.inserirItemPedido(objItemPedido);
    }

    public void excluir(String id_pedido) throws SQLException {
        oPersistencia.excluirItemPedido(Integer.parseInt(id_pedido));
    }

    public ArrayList<Model_Item_Pedido> listar() throws SQLException {
        return oPersistencia.listarItemPedido();
    }

}