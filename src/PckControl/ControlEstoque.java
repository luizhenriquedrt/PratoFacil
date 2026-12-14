package PckControl;

import java.sql.SQLException;
import java.util.ArrayList;

import Pck_Model.ModelEstoque;
import Pck_Persistencia.PersistenciaEstoque;

public class ControlEstoque {

    PersistenciaEstoque oPersistencia = new PersistenciaEstoque();

    public void salvar(String nome_produto, String categoria_produto, String quantidade) throws Exception {
        ModelEstoque objEstoque = new ModelEstoque();
        objEstoque.setNome_Produto(nome_produto);
        objEstoque.setCategoria_Produto(categoria_produto);
        objEstoque.setQuantidade(Integer.parseInt(quantidade));
        oPersistencia.inserirEstoque(objEstoque);
    }

    public void atualizar(String codigo, String nome_produto, String categoria_produto, String quantidade) throws Exception {
        ModelEstoque objEstoque = new ModelEstoque();
        objEstoque.setId_Produto(Integer.parseInt(codigo));
        objEstoque.setNome_Produto(nome_produto);
        objEstoque.setCategoria_Produto(categoria_produto);
        objEstoque.setQuantidade(Integer.parseInt(quantidade));
        oPersistencia.atualizarEstoque(objEstoque);
    }

    public void excluir(String codigo) throws Exception {
        oPersistencia.excluirEstoque(Integer.parseInt(codigo));
    }

    public ModelEstoque consultar(String nome) throws Exception {
        return oPersistencia.consultarEstoque(nome);
    }

    public ArrayList<ModelEstoque> listar() throws Exception {
        return oPersistencia.listarEstoque();
    }

}