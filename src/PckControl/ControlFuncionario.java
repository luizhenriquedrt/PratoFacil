package PckControl;

import java.sql.SQLException;
import java.util.ArrayList;

import Pck_Model.ModelFuncionario;
import Pck_Persistencia.PersistenciaFuncionario;

public class ControlFuncionario {

    PersistenciaFuncionario oPersistencia = new PersistenciaFuncionario();

    public void salvar(String cargo, String nome, String sobrenome, String endereco, String telefone, String salario) throws SQLException {
        ModelFuncionario objFuncionario = new ModelFuncionario();
        objFuncionario.setCargo(cargo);
        objFuncionario.setNome(nome);
        objFuncionario.setSobrenome(sobrenome);
        objFuncionario.setEndereco(endereco);
        objFuncionario.setTelefone(telefone);
        objFuncionario.setSalario(Double.parseDouble(salario));
        oPersistencia.inserirFuncionario(objFuncionario);
    }

    public void atualizar(String codigo, String cargo, String nome, String sobrenome, String endereco, String telefone, String salario) throws SQLException{
        ModelFuncionario objFuncionario = new ModelFuncionario();
        objFuncionario.setId_Funcionario(Integer.parseInt(codigo));
        objFuncionario.setCargo(cargo);
        objFuncionario.setNome(nome);
        objFuncionario.setSobrenome(sobrenome);
        objFuncionario.setEndereco(endereco);
        objFuncionario.setTelefone(telefone);
        objFuncionario.setSalario(Double.parseDouble(salario));
        oPersistencia.atualizarFuncionario(objFuncionario);
    }

    public void excluir(String codigo) throws Exception{
        oPersistencia.excluirFuncionario(Integer.parseInt(codigo));
    }

    public ArrayList<ModelFuncionario> listar() throws Exception {
        return oPersistencia.listarFuncionarios();
    }

}
