package Pck_Model;

public class ModelFuncionario {

    private int id_funcionario;
    private String cargo;
    private String nome;
    private String sobrenome;
    private String endereco;
    private String telefone;
    private double salario;

    public int getId_Funcionario(){
        return id_funcionario;
    }

    public void setId_Funcionario(int id){
        if(id<0){ throw new IllegalArgumentException("Codigo inválido"); }
        this.id_funcionario = id;
    }

    public String getCargo(){
        return cargo;
    }

    public void setCargo(String cargo){
        if(cargo==null || cargo.trim().isEmpty()){ throw new IllegalArgumentException("Cargo obrigatorio"); }
        if(cargo.length()>10){ throw new IllegalArgumentException("Nome maximo 10 caracteres"); }
        this.cargo = cargo;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome==null || nome.trim().isEmpty()){ throw new IllegalArgumentException("Nome obrigatorio"); }
        if(nome.length()>15){ throw new IllegalArgumentException("Nome maximo 15 caracteres"); }
        this.nome = nome;
    }

    public String getSobrenome(){
        return sobrenome;
    }

    public void setSobrenome(String sobrenome){
        if(sobrenome==null || sobrenome.trim().isEmpty()){ throw new IllegalArgumentException("Sobrenome obrigatorio"); }
        if(sobrenome.length()>30){ throw new IllegalArgumentException("Nome maximo 30 caracteres"); }
        this.sobrenome = sobrenome;
    }

    public String getEndereco(){
        return endereco;
    }

    public void setEndereco(String endereco){
        if(endereco==null || endereco.trim().isEmpty()){ throw new IllegalArgumentException("Endereco obrigatorio"); }
        if(endereco.length()>50){ throw new IllegalArgumentException("Nome maximo 50 caracteres"); }
        this.endereco = endereco;
    }

    public String getTelefone(){
        return telefone;
    }

    public void setTelefone(String telefone){
        if(telefone==null || !telefone.matches("\\d{11}")){ throw new IllegalArgumentException("Telefone deve ter 11 digitos"); }
        this.telefone = telefone;
    }

    public double getSalario(){
        return salario;
    }
    
    public void setSalario(double salario){
        if(salario < 0 || Double.toString(salario).trim().isEmpty()){ throw new IllegalArgumentException("Salário inválido"); }
        this.salario = salario;
    }



}
