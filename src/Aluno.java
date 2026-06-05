public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;

    public Aluno(String nome, double nota1, double nota2){
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double media(){
        double resultadoMedia = (nota1 + nota2) / 2;
        return resultadoMedia;
    }

    public String verificarSituacao(){
        if (media() >= 7){
            return "Aprovado";
        } else{
            return "Reprovado";
        }
    }

    public String exibirDados(){
        return "Nome: " + nome + "/n Média: " + media() + "\n Situação: " + verificarSituacao();


    }

}

