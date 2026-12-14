package PckControl;

import java.sql.SQLException;
import java.util.ArrayList;

import Pck_Model.ModelCardapio;
import Pck_Persistencia.PersistenciaCardapio;

public class ControlCardapio {

    PersistenciaCardapio oPersistencia = new PersistenciaCardapio();

    public void salvar(String nome, String preco) throws SQLException {
        ModelCardapio objCardapio = new ModelCardapio();
        objCardapio.setNome(nome);
        objCardapio.setPreco(Double.parseDouble(preco));
        oPersistencia.inserirCardapio(objCardapio);
    }

    public void atualizar(String codigo, String nome, String preco) throws SQLException {
        ModelCardapio objCardapio = new ModelCardapio();
        objCardapio.setId_Prod_Cardapio(Integer.parseInt(codigo));
        objCardapio.setNome(nome);
        objCardapio.setPreco(Double.parseDouble(preco));
        oPersistencia.atualizarCardapio(objCardapio);
    }

    public void excluir(String codigo) throws SQLException {
        oPersistencia.excluirCardapio(Integer.parseInt(codigo));
    }

    public ModelCardapio consultar(String nome) throws SQLException {
        return oPersistencia.consultarCardapio(nome);
    }

    public ArrayList<ModelCardapio> listar() throws SQLException {
        return oPersistencia.listarCardapio();
    }

}