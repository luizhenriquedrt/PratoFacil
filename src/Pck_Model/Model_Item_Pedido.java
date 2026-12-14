package Pck_Model;

public class Model_Item_Pedido {

    private int id_item;
    private int quantidade;
    private int id_pedido;
    private int id_prod_cardapio;

    public int getId_Item(){
        return id_item;
    }

    public void setId_Item(int id_item){
        if(id_item<0){ throw new IllegalArgumentException("Codigo inválido"); }
        this.id_item = id_item;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        if(quantidade < 0 || Integer.toString(quantidade).trim().isEmpty()){ throw new IllegalArgumentException("Quantidade inválida"); }
        this.quantidade = quantidade;
    }

    public int getId_Pedido(){
        return id_pedido;
    }

    public void setId_Pedido(int id_pedido){
        if(id_pedido<0){ throw new IllegalArgumentException("Codigo inválido"); }
        this.id_pedido = id_pedido;
    }

    public int getId_Prod_Cardapio(){
        return id_prod_cardapio;
    }

    public void setId_Prod_Cardapio(int id_prod_cardapio){
        if(id_prod_cardapio<0){ throw new IllegalArgumentException("Codigo inválido"); }
        this.id_prod_cardapio = id_prod_cardapio;
    }


}
