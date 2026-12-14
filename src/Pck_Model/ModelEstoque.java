package Pck_Model;

public class ModelEstoque {

    private int id_produto;
    private String nome_produto;
    private String categoria_produto;
    private int quantidade;

    public int getId_Produto(){
        return id_produto;
    }
    public void setId_Produto(int id_produto){
        if(id_produto<0){ throw new IllegalArgumentException("Codigo inválido"); }
        this.id_produto = id_produto;
    }

    public String getNome_Produto(){
        return nome_produto;
    }

    public void setNome_Produto(String nome_produto){
        if(nome_produto==null || nome_produto.trim().isEmpty()){ throw new IllegalArgumentException("Nome obrigatorio"); }
        if(nome_produto.length()>50){ throw new IllegalArgumentException("Nome maximo 50 caracteres"); }
        this.nome_produto = nome_produto;
    }

    public String getCategoria_Produto(){
        return categoria_produto;
    }

    public void setCategoria_Produto(String categoria_produto){
        if(categoria_produto==null || categoria_produto.trim().isEmpty()){ throw new IllegalArgumentException("Categoria obrigatoria"); }
        if(categoria_produto.length()>20){ throw new IllegalArgumentException("Nome maximo 20 caracteres"); }
        this.categoria_produto = categoria_produto;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        if(Double.toString(quantidade)==null || Double.toString(quantidade).trim().isEmpty()){ throw new IllegalArgumentException("Quantidade obrigatoria"); }
        if(quantidade<=0){ throw new IllegalArgumentException("A quantidade deve ser maior que 0"); }
        this.quantidade = quantidade;
    }

    public String toString(){
        return this.nome_produto;
    }

}
