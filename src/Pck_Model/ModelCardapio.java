package Pck_Model;

public class ModelCardapio {

    private int id_prod_cardapio;
    private String nome;
    private double preco;

    public int getId_Prod_Cardapio(){
        return id_prod_cardapio;
    }

    public void setId_Prod_Cardapio(int id_prod_cardapio){
        if(id_prod_cardapio < 0){ throw new IllegalArgumentException("Código inválido"); }
        this.id_prod_cardapio = id_prod_cardapio;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome==null || nome.trim().isEmpty()){ throw new IllegalArgumentException("Nome obrigatorio"); }
        if(nome.length()>50){ throw new IllegalArgumentException("Nome maximo 50 caracteres"); }
        this.nome = nome;
    }

    public double getPreco(){
        return preco;
    }

    public void setPreco(double preco){
        if(Double.toString(preco)==null || Double.toString(preco).trim().isEmpty()){ throw new IllegalArgumentException("Preço obrigatorio"); }
        if(preco<=0){ throw new IllegalArgumentException("O preço deve ser maior que 0"); }
        this.preco = preco;
    }

    public String toString(){
        return this.nome;
    }

}
