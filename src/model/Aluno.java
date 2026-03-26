// Subclasse de pessoa
package model;

public class Aluno extends Pessoa {
    // ATRIBUTOS DA CLASSSE
    private String matricula;
    private double nota;

    // Métodos
    // construtor
    public Aluno(String nome, String cpf, String dataNasc, String matricula){
        super(nome, cpf, dataNasc);
        this.matricula = matricula;
    }
    // getters and setters

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
    
    // Exibir info 2.0 (Informações do aluno)
    @Override // --> reescrevendo método e reaproveitando da superclasse | polimorfismo de classe
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Matrícula: "+matricula);
    }
}
