package PckControl;

import java.sql.SQLException;
import java.util.ArrayList;

import Pck_Model.Model_Ingrediente;
import Pck_Persistencia.PersistenciaIngrediente;

public class ControlIngrediente {

    PersistenciaIngrediente oPersistencia = new PersistenciaIngrediente();

    public void salvar(String qtd_necessaria, String id_produto, String id_prod_cardapio) throws Exception {
        Model_Ingrediente objIngrediente = new Model_Ingrediente();
        objIngrediente.setQtd_Necessaria(Integer.parseInt(qtd_necessaria));
        objIngrediente.setId_Produto(Integer.parseInt(id_produto));
        objIngrediente.setId_Prod_Cardapio(Integer.parseInt(id_prod_cardapio));
        oPersistencia.inserirIngrediente(objIngrediente);
    }

    public void atualizar(String codigo, String qtd_necessaria, String id_produto, String id_prod_cardapio) throws Exception {
        Model_Ingrediente objIngrediente = new Model_Ingrediente();
        objIngrediente.setId_Receita(Integer.parseInt(codigo));
        objIngrediente.setQtd_Necessaria(Integer.parseInt(qtd_necessaria));
        objIngrediente.setId_Produto(Integer.parseInt(id_produto));
        objIngrediente.setId_Prod_Cardapio(Integer.parseInt(id_prod_cardapio));
        oPersistencia.atualizarIngrediente(objIngrediente);
    }

    public void excluir(String codigo) throws Exception {
        oPersistencia.excluirIngrediente(Integer.parseInt(codigo));
    }

    public void excluirPorCardapio(String codigo) throws Exception {
        oPersistencia.excluirIngredienteCardapio(Integer.parseInt(codigo));
    }

    public ArrayList<Model_Ingrediente> listar() throws Exception {
        return oPersistencia.listarIngrediente();
    }

}