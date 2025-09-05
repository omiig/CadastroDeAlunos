package modelos;

public class Aluno {
    private String nome;
    private int matricula;
    private String curso;


    public Aluno(String nome, String curso, int matricula) {
        this.nome = nome;
        this.curso = curso;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    @Override
    public String toString() {
        return "Aluno: "+nome+"\n"+
                "Curso: "+curso+"\n"+
                "Matrícula: "+matricula+"\n";
    }
}
