package Pck_Model;

public class Model_Ingrediente {

    private int id_receita;
    private int qtd_necessaria;
    private int id_produto;
    private int id_prod_cardapio;

    public int getId_Receita(){
        return id_receita;
    }

    public void setId_Receita(int id_receita){
        if(id_receita < 0){ throw new IllegalArgumentException("Código inválido"); }
        this.id_receita = id_receita;
    }

    public int getQtd_Necessaria(){
        return qtd_necessaria;
    }

    public void setQtd_Necessaria(int qtd_necessaria){
        if(qtd_necessaria < 0 || Integer.toString(qtd_necessaria).trim().isEmpty()) { throw new IllegalArgumentException("Quantidade inválida"); }
        this.qtd_necessaria = qtd_necessaria;
    }

    public int getId_Produto(){
        return id_produto;
    }

    public void setId_Produto(int id_produto){
        if(id_produto < 0) { throw new IllegalArgumentException("Código inválido"); }
        this.id_produto = id_produto;
    }

    public int getId_Prod_Cardapio(){
        return id_prod_cardapio;
    }

    public void setId_Prod_Cardapio(int id_prod_cardapio){
        if(id_prod_cardapio < 0){ throw new IllegalArgumentException("Código inválido"); }
        this.id_prod_cardapio = id_prod_cardapio;
    }


}
