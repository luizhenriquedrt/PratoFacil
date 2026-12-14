package Pck_Model;

public class ModelTabelaPedido {

    private String nome;
    private int quantidade;
    private int id_pedido;
    private int id_mesa;
    private String hora_inicio;
    private String hora_fim;
    private String status_pedido;
    private String status_pagamento;

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome==null || nome.trim().isEmpty()){ throw new IllegalArgumentException("Nome obrigatorio"); }
        if(nome.length()>50){ throw new IllegalArgumentException("Nome maximo 50 caracteres"); }
        this.nome = nome;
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
        if(id_pedido<0){ throw new IllegalArgumentException("Número inválido"); }
        this.id_pedido = id_pedido;
    }

    public int getId_Mesa(){
        return id_mesa;
    }

    public void setId_Mesa(int id_mesa){
        if(id_mesa<0){ throw new IllegalArgumentException("Número inválido"); }
        this.id_mesa = id_mesa;
    }

    public String getHora_Inicio(){
        return hora_inicio;
    }

    public void setHora_Inicio(String hora_inicio){
        if(hora_inicio==null){ throw new IllegalArgumentException("Hora de inicio do preparo obrigatoria"); }
        this.hora_inicio = hora_inicio;
    }

    public String getHora_Fim(){
        return hora_fim;
    }

    public void setHora_Fim(String hora_fim){
        this.hora_fim = hora_fim;
    }

    public String getStatus_Pedido(){
        return status_pedido;
    }

    public void setStatus_Pedido(String status_pedido){
        if(status_pedido==null || status_pedido.trim().isEmpty()){ throw new IllegalArgumentException("Status do pedido obrigatorio"); }
        if(status_pedido.length()>10){ throw new IllegalArgumentException("Nome maximo 10 caracteres"); }
        this.status_pedido = status_pedido;
    }

    public String getStatus_pagamento() {
        return status_pagamento;
    }

    public void setStatus_pagamento(String status_pagamento) {
        if(status_pagamento==null || status_pagamento.trim().isEmpty()){ throw new IllegalArgumentException("Status do pagamento obrigatorio"); }
        if(status_pagamento.length()>20){ throw new IllegalArgumentException("Nome maximo 20 caracteres"); }
        this.status_pagamento = status_pagamento;
    }
}
