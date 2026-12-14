package PckControl;

import java.sql.SQLException;
import java.util.ArrayList;

import Pck_Model.ModelCargo;
import Pck_Persistencia.PersistenciaCargo;

public class ControlCargo {

    PersistenciaCargo oPersistencia = new PersistenciaCargo();

    public void inserir(String cargo, String login_cargo, String senha_cargo) throws SQLException{
        ModelCargo objCargo = new ModelCargo();
        objCargo.setCargo(cargo);
        objCargo.setLogin_Cargo(login_cargo);
        objCargo.setSenha_Cargo(senha_cargo);
        oPersistencia.inserirCargo(objCargo);
    }

    public void alterar(String codigo, String cargo, String login_cargo, String senha_cargo) throws SQLException {
        ModelCargo objCargo = new ModelCargo();
        objCargo.setId_Cargo(Integer.parseInt(codigo));
        objCargo.setCargo(cargo);
        objCargo.setLogin_Cargo(login_cargo);
        objCargo.setSenha_Cargo(senha_cargo);
        oPersistencia.atualizarCargo(objCargo);
    }

    public void excluir(int codigo) throws Exception {
        oPersistencia.excluirCargo(codigo);
    }

    public ModelCargo consultar(String codigo) throws Exception {
        return oPersistencia.consultarCargo(Integer.parseInt(codigo));
    }

    public ArrayList<ModelCargo> listar() throws Exception {
        return oPersistencia.listarCargo();
    }

    public boolean validarGerente(){
        return oPersistencia.validarGerente();
    }

    public boolean validarLogin(String login, String senha)  throws Exception {
        return oPersistencia.validarLogin(login, senha);
    }

    public String validarCargo(String login, String senha) throws Exception {
        return oPersistencia.validarCargo(login, senha);
    }

}