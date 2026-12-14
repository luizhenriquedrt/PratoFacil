package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ModelEstoque;

public class PersistenciaEstoque {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public void inserirEstoque(ModelEstoque objEstoque) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_INS_ESTOQUE(?,?,?)}");
        oCall.setString(1, objEstoque.getNome_Produto());
        oCall.setString(2, objEstoque.getCategoria_Produto());
        oCall.setInt(3, objEstoque.getQuantidade());
        oCall.execute();
        oCall.close();
    }

    public void atualizarEstoque(ModelEstoque objEstoque) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_ESTOQUE(?,?,?,?)}");
        oCall.setInt(1, objEstoque.getId_Produto());
        oCall.setString(2, objEstoque.getNome_Produto());
        oCall.setString(3, objEstoque.getCategoria_Produto());
        oCall.setInt(4, objEstoque.getQuantidade());
        oCall.execute();
        oCall.close();
    }


    public void excluirEstoque(int id_produto) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_ESTOQUE(?)}");
        oCall.setInt(1, id_produto);
        oCall.execute();
        oCall.close();
    }

    public ModelEstoque consultarEstoque(String nome_produto) throws SQLException {
        ModelEstoque objEstoque = new ModelEstoque();
        oCall = oConectar.conectar().prepareCall("{? = call fn_obter_id_produto(?)}");
        oCall.registerOutParameter(1, Types.INTEGER);
        oCall.setString(2, nome_produto);
        oCall.execute();
        int id = oCall.getInt(1);
        objEstoque.setId_Produto(id);
        oCall.close();
        return objEstoque;
    }

    public ArrayList<ModelEstoque> listarEstoque() throws SQLException {
        ArrayList<ModelEstoque> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_ESTOQUE()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            ModelEstoque objEstoque = new ModelEstoque();
            objEstoque.setId_Produto(oResultSet.getInt("id_produto"));
            objEstoque.setNome_Produto(oResultSet.getString("nome_produto"));
            objEstoque.setCategoria_Produto(oResultSet.getString("categoria_produto"));
            objEstoque.setQuantidade(oResultSet.getInt("quantidade"));
            lista.add(objEstoque);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }
}