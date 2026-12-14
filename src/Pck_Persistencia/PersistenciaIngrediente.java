package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Pck_DAO.ConexaoMySql;
import Pck_Model.Model_Ingrediente;

public class PersistenciaIngrediente {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public void inserirIngrediente(Model_Ingrediente objIngrediente) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_INS_RECEITA(?,?,?)}");
        oCall.setInt(1, objIngrediente.getQtd_Necessaria());
        oCall.setInt(2, objIngrediente.getId_Produto());
        oCall.setInt(3, objIngrediente.getId_Prod_Cardapio());
        oCall.execute();
        oCall.close();
    }

    public void atualizarIngrediente(Model_Ingrediente objIngrediente) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_RECEITA(?,?,?,?,?)}");
        oCall.setInt(1, objIngrediente.getId_Receita());
        oCall.setInt(2, objIngrediente.getQtd_Necessaria());
        oCall.setInt(3, objIngrediente.getId_Produto());
        oCall.setInt(4, objIngrediente.getId_Prod_Cardapio());
        oCall.execute();
        oCall.close();
    }

    // exclui ingrediente/receita usando procedure
    public void excluirIngrediente(int id_receita) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_RECEITA(?)}");
        oCall.setInt(1, id_receita);
        oCall.execute();
        oCall.close();
    }

    public void excluirIngredienteCardapio(int id_prod_cardapio) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_RECEITA_CARD(?)}");
        oCall.setInt(1, id_prod_cardapio);
        oCall.execute();
        oCall.close();
    }


    public ArrayList<Model_Ingrediente> listarIngrediente() throws SQLException {
        ArrayList<Model_Ingrediente> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_RECEITA()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            Model_Ingrediente objIngrediente = new Model_Ingrediente();
            objIngrediente.setId_Receita(oResultSet.getInt("id_receita"));
            objIngrediente.setQtd_Necessaria(oResultSet.getInt("qtd_necessaria"));
            objIngrediente.setId_Produto(oResultSet.getInt("id_produto"));
            objIngrediente.setId_Prod_Cardapio(oResultSet.getInt("id_prod_cardapio"));
            lista.add(objIngrediente);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }
}