// import model.Aluno;
// import model.Pessoa;

import view.CursoView;

public class App {
    public static void main(String[] args) throws Exception {
        //Aqui eu executo as ações
        // //Vamos instanciar(criar um obj) um objeto da classe pessoa
        // Pessoa pes1 = new Aluno("Fulano", "123.456.789-00", "29/02/2000", "12345");
        // pes1.exibirInfo();
        new CursoView().menu();
    }
}
