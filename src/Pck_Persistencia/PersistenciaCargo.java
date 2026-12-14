package Pck_Persistencia;

import java.sql.*;
import java.util.ArrayList;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ModelCargo;

public class PersistenciaCargo {

    CallableStatement oCall;
    ConexaoMySql oConectar = new ConexaoMySql();
    ResultSet oResultSet;

    public void inserirCargo(ModelCargo objCargo) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_INS_CARGO(?,?,?)}");
        oCall.setString(1, objCargo.getCargo());
        oCall.setString(2, objCargo.getLogin_Cargo());
        oCall.setString(3, objCargo.getSenha_Cargo());
        oCall.execute();
        oCall.close();
    }

    public void atualizarCargo(ModelCargo objCargo) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_SET_CARGO(?,?,?,?)}");
        oCall.setInt(1, objCargo.getId_Cargo());
        oCall.setString(2, objCargo.getCargo());
        oCall.setString(3, objCargo.getLogin_Cargo());
        oCall.setString(4, objCargo.getSenha_Cargo());
        oCall.execute();
        oCall.close();
    }

    public void excluirCargo(int id_cargo) throws SQLException {
        oCall = oConectar.conectar().prepareCall("{call PROC_DEL_CARGO(?)}");
        oCall.setInt(1, id_cargo);
        oCall.execute();
        oCall.close();
    }

    public ModelCargo consultarCargo(int id_cargo) throws SQLException {
        ModelCargo objCargo = new ModelCargo();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_CARGO_ID(?)}");
        oCall.setInt(1, id_cargo);
        oResultSet = oCall.executeQuery();
        if (oResultSet.next()) {
            objCargo.setId_Cargo(oResultSet.getInt("id_cargo"));
            objCargo.setCargo(oResultSet.getString("cargo"));
            objCargo.setLogin_Cargo(oResultSet.getString("login_cargo"));
            objCargo.setSenha_Cargo(oResultSet.getString("senha_cargo"));
        }
        oResultSet.close();
        oCall.close();
        return objCargo;
    }

    public ArrayList<ModelCargo> listarCargo() throws SQLException {
        ArrayList<ModelCargo> lista = new ArrayList<>();
        oCall = oConectar.conectar().prepareCall("{call PROC_SEL_CARGO()}");
        oResultSet = oCall.executeQuery();
        while (oResultSet.next()) {
            ModelCargo objCargo = new ModelCargo();
            objCargo.setId_Cargo(oResultSet.getInt("id_cargo"));
            objCargo.setCargo(oResultSet.getString("cargo"));
            objCargo.setLogin_Cargo(oResultSet.getString("login_cargo"));
            objCargo.setSenha_Cargo(oResultSet.getString("senha_cargo"));
            lista.add(objCargo);
        }
        oResultSet.close();
        oCall.close();
        return lista;
    }

    public boolean validarGerente() {
        String sql = "SELECT * FROM CARGO WHERE CARGO = 'Gerente'";
        try {
            Connection conexao = oConectar.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql);
            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next();
            }
        } catch (SQLException erro) {
            erro.printStackTrace();
            return false;
        }
    }

    public boolean validarLogin(String login, String senha) {
        String sql = "SELECT * FROM CARGO WHERE login_cargo = ? AND senha_cargo = ?";
        try {
            Connection conexao = oConectar.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, login);
            comando.setString(2, senha);
            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next();
            }
        } catch (SQLException erro) {
            erro.printStackTrace();
            return false;
        }
    }

    public String validarCargo(String login, String senha) {
        String sql = "SELECT cargo FROM CARGO WHERE login_cargo = ? AND senha_cargo = ?";
        try {
            Connection conexao = oConectar.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, login);
            comando.setString(2, senha);
            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getString("cargo");
                }
            }
        } catch (SQLException erro) {
            erro.printStackTrace();
        }
        return null;
    }
}