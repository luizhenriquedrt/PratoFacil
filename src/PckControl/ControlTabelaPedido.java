package PckControl;

import Pck_Model.ModelPedido;
import Pck_Model.ModelTabelaPedido;
import Pck_Persistencia.PersistenciaPedido;
import Pck_Persistencia.PersistenciaTabelaPedido;

import java.sql.SQLException;
import java.util.ArrayList;

public class ControlTabelaPedido {

    PersistenciaTabelaPedido oPersistencia = new PersistenciaTabelaPedido();

    public ArrayList<ModelTabelaPedido> listarCozinha() throws SQLException {
        return oPersistencia.listarTabelaCozinha();
    }

    public ArrayList<ModelTabelaPedido> listarCaixa() throws SQLException{
        return oPersistencia.listarTabelaCaixa();
    }

}
