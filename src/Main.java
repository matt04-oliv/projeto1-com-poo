import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Aluno aluno1 = new Aluno("Matheus", 10, 5);

        aluno1.media();
        aluno1.verificarSituacao();
        System.out.println(aluno1.exibirDados());
        aluno1.exibirDados();

        Aluno aluno2 = new Aluno("bilola", 5, 3);

        aluno2.media();
        aluno2.verificarSituacao();
        System.out.println(aluno2.exibirDados());

    }
}
