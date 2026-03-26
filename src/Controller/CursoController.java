package Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Aluno;
import model.Professor;

public class CursoController {
    // classe que vai fazer a interação entre os modelos e a interface view

    // atributos
    private String nomeCurso;
    private Professor professor;
    private List<Aluno> alunosList;

    // métodos
    // construtor
    // na criação do curso, deve-se passar o nome do curso e o professor do curso
    public CursoController(String nomeCurso, Professor professor){
         this.nomeCurso = nomeCurso;
         this.professor = professor;
         this.alunosList = new ArrayList<>(); // vetor de objetos alunos
    }

    // crud --> create, read, update, delete
    // adicionar um aluno (create)
    public void adicionarAluno (Aluno aluno){
        alunosList.add(aluno);
    }

    // Exibir curso(read)
    public void infoCurso(){
        System.out.println("Nome curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
        System.out.println("------------------------------");
        // imprimir a lista de aluno
        for (Aluno aluno : alunosList){
            System.out.println(aluno.getNome());
        }
        System.out.println("------------------------------");
    }

    // update (lançar notas)
    public void addNotas(){
        Scanner sc = new Scanner(System.in);
        for (Aluno aluno : alunosList){
            System.out.println("Informe a nota do aluno: "+aluno.getNome());
            aluno.setNota(sc.nextDouble());
        }
    }

    public void statusCurso(){
        System.out.println("Nome curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
        System.out.println("------------------------------");
        // imprimir a lista de aluno
        for (Aluno aluno : alunosList){
            System.out.println(aluno.getNome()+ " - Nota: "+aluno.getNota());
        }
        System.out.println("------------------------------");
    }

    // delete
    
}