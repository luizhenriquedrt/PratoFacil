package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ModelCardapio;
import Pck_Model.ModelEstoque;

public class PersistenciaCardapio {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public void inserirCardapio(ModelCardapio objCardapio) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_INS_CARDAPIO(?,?)}");
        oCall.setString(1, objCardapio.getNome());
        oCall.setDouble(2, objCardapio.getPreco());
        oCall.execute();
        oCall.close();
    }

    public void atualizarCardapio(ModelCardapio objCardapio) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_CARDAPIO(?,?,?)}");
        oCall.setInt(1, objCardapio.getId_Prod_Cardapio());
        oCall.setString(2, objCardapio.getNome());
        oCall.setDouble(3, objCardapio.getPreco());
        oCall.execute();
        oCall.close();
    }

    public void excluirCardapio(int id_prod_cardapio) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_CARDAPIO(?)}");
        oCall.setInt(1, id_prod_cardapio);
        oCall.execute();
        oCall.close();
    }

    public ModelCardapio consultarCardapio(String nome) throws SQLException {
        ModelCardapio objCardapio = new ModelCardapio();
        oCall = oConectar.conectar().prepareCall("{? = call fn_obter_id_prod_cardapio(?)}");
        oCall.registerOutParameter(1, Types.INTEGER);
        oCall.setString(2, nome);
        oCall.execute();
        int id = oCall.getInt(1);
        objCardapio.setId_Prod_Cardapio(id);
        oCall.close();
        return objCardapio;
    }

    public ArrayList<ModelCardapio> listarCardapio() throws SQLException {
        ArrayList<ModelCardapio> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_CARDAPIO()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            ModelCardapio objCardapio = new ModelCardapio();
            objCardapio.setId_Prod_Cardapio(oResultSet.getInt("id_prod_cardapio"));
            objCardapio.setNome(oResultSet.getString("nome"));
            objCardapio.setPreco(oResultSet.getDouble("preco"));
            lista.add(objCardapio);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }
}