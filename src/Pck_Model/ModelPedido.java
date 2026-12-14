package Pck_Model;

public class ModelPedido {

    private int id_pedido;
    private int id_mesa;
    private String hora_inicio;
    private String hora_fim;
    private String status_pedido;
    private String status_pagamento;

    public int getId_Pedido(){
        return id_pedido;
    }

    public void setId_Pedido(int id_pedido){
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
        this.status_pedido = status_pedido;
    }

    public String getStatus_pagamento() {
        return status_pagamento;
    }

    public void setStatus_pagamento(String status_pagamento) {
        this.status_pagamento = status_pagamento;
    }
}
