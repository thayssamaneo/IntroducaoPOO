package view;

import java.util.Scanner;

import Controller.CursoController;
import model.Professor;
import model.Aluno;

public class CursoView {
    // atributo
    Professor jp = new Professor("João Pereira", "123.456", "10/10/1910", 18000);
    // instanciar obj de cursocontroller
    CursoController cursoJava = new CursoController("Programação Java", jp);

    // métodos view (tela interativa CLI)
    int operacao; // escolher a ação
    boolean continuar = true; // continuar com a ação
    Scanner sc = new Scanner(System.in); // entrada de dados

    public void menu(){
        while (continuar) {
            System.out.println("--- GERENCIAMENTO DE CURSO ---");
            System.out.println("|1. Cadastrar Aluno          |");
            System.out.println("|2. Informação do Curso      |");
            System.out.println("|3. Lançar Nota dos Alunos   |");
            System.out.println("|4. Status da Turma          |");
            System.out.println("|5. Sair                     |");
            System.out.println("-- Escolha a Opção Desejada --");
            operacao = sc.nextInt();

            switch (operacao) {
                case 1:
                    Aluno aluno = cadastrarAluno();
                    cursoJava.adicionarAluno(aluno);
                    break;
                case 2:
                    cursoJava.infoCurso();
                    break;
                case 3:
                    cursoJava.addNotas();
                    break;
                case 4:
                    cursoJava.statusCurso();
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                
                default:
                    System.out.println("Informe uma opção válida.");
                break;
            }
        }
    }

    private Aluno cadastrarAluno(){
        System.out.println("Digite o nome do aluno");
        String nome = sc.next();
        System.out.println("Informe o CPF do aluno");
        String cpf = sc.next();
        System.out.println("Informe a data de nascimento do aluno");
        String dataNasc = sc.next();
        System.out.println("Informe a matrícula do aluno");
        String matricula = sc.next();
        return new Aluno(nome, cpf, dataNasc, matricula);    
    }

}
