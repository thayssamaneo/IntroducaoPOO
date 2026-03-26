package model;

public abstract class Pessoa {
    //atributos
    String cpf;
    String nome;
    String dataNasc;

    //métodos

    //Construtor
    //metodo que tem o mesmo nome da classe
    public Pessoa(String nome, String cpf, String dataNasc){
        this.cpf = cpf;
        this.nome = nome;
        this.dataNasc = dataNasc;
    }

    //getters and Setters
    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public void setdataNasc(String dataNasc){
        this.dataNasc = dataNasc;
    }

    public String dataNasc(){
        return dataNasc;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Exibir informações
    public void exibirInfo(){
        System.out.println("Nome: "+nome);
        System.out.println("CPF: "+cpf);
    }
}