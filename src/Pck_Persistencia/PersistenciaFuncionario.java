package Pck_Persistencia;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ModelFuncionario;

public class PersistenciaFuncionario {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public void inserirFuncionario(ModelFuncionario objFuncionario) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_INS_FUNCIONARIO(?,?,?,?,?,?)}");
        oCall.setString(1, objFuncionario.getCargo());
        oCall.setString(2, objFuncionario.getNome());
        oCall.setString(3, objFuncionario.getSobrenome());
        oCall.setString(4, objFuncionario.getEndereco());
        oCall.setString(5, objFuncionario.getTelefone());
        oCall.setDouble(6, objFuncionario.getSalario());
        oCall.execute();
        oCall.close();
    }

    public void atualizarFuncionario(ModelFuncionario objFuncionario) throws SQLException{
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_FUNCIONARIO(?,?,?,?,?,?,?)}");
        oCall.setInt(1, objFuncionario.getId_Funcionario());
        oCall.setString(2, objFuncionario.getCargo());
        oCall.setString(3, objFuncionario.getNome());
        oCall.setString(4, objFuncionario.getSobrenome());
        oCall.setString(5, objFuncionario.getEndereco());
        oCall.setString(6, objFuncionario.getTelefone());
        oCall.setDouble(7, objFuncionario.getSalario());
        oCall.execute();
        oCall.close();
    }

    public void excluirFuncionario(int codigo) throws SQLException{
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_FUNCIONARIO(?)}");
        oCall.setInt(1, codigo);
        oCall.execute();
        oCall.close();
    }

    public ArrayList<ModelFuncionario> listarFuncionarios() throws SQLException {
        ArrayList<ModelFuncionario> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_FUNCIONARIO()}");
        oResultSet = oCall.executeQuery();
        while(oResultSet.next()){
            ModelFuncionario objFuncionario = new ModelFuncionario();
            objFuncionario.setId_Funcionario(oResultSet.getInt("id_funcionario"));
            objFuncionario.setCargo(oResultSet.getString("cargo"));
            objFuncionario.setNome(oResultSet.getString("nome"));
            objFuncionario.setSobrenome(oResultSet.getString("sobrenome"));
            objFuncionario.setEndereco(oResultSet.getString("endereco"));
            objFuncionario.setTelefone(oResultSet.getString("telefone"));
            objFuncionario.setSalario(oResultSet.getDouble("salario"));
            lista.add(objFuncionario);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }
}
