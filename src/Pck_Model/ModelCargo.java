package Pck_Model;

public class ModelCargo {

    private int id_cargo;
    private String cargo;
    private String login_cargo;
    private String senha_cargo;

    public int getId_Cargo(){
        return id_cargo;
    }

    public void setId_Cargo(int id_cargo){
        if(id_cargo<0){ throw new IllegalArgumentException("Codigo inválido"); }
        this.id_cargo = id_cargo;
    }

    public String getCargo(){
        return cargo;
    }

    public void setCargo(String cargo){
        if(cargo==null || cargo.trim().isEmpty()){ throw new IllegalArgumentException("Cargo obrigatorio"); }
        if(cargo.length()>10){ throw new IllegalArgumentException("Nome maximo 10 caracteres"); }
        this.cargo = cargo;
    }

    public String getLogin_Cargo(){
        return login_cargo;
    }

    public void setLogin_Cargo(String login_cargo){
        if(login_cargo==null || login_cargo.trim().isEmpty()){ throw new IllegalArgumentException("Login obrigatorio"); }
        if(login_cargo.length()>30){ throw new IllegalArgumentException("Login maximo de 30 caracteres"); }
        this.login_cargo = login_cargo;
    }

    public String getSenha_Cargo(){
        return senha_cargo;
    }

    public void setSenha_Cargo(String senha_cargo){
        if(senha_cargo==null || senha_cargo.trim().isEmpty()){ throw new IllegalArgumentException("Senha obrigatoria"); }
        if(senha_cargo.length()>30){ throw new IllegalArgumentException("Senha maxima de 30 caracteres"); }
        this.senha_cargo = senha_cargo;
    }

}
