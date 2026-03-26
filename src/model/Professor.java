// Subclasse de pessoa
package model;

public class Professor extends Pessoa{
    // ATRIBUTOS
    private double salario;
    
    // MÉTODOS
    //CONSTRUTOR
    public Professor (String nome, String cpf, String dataNasc, double salario){
        super(nome, cpf, dataNasc);
        this.salario = salario;
    }
    // getters and setters

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Exibir informações 3.0
    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Salário: R$"+salario);
    }
}
