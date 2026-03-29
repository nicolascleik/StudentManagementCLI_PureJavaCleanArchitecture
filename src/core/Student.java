package core;

public class Student {
    private String nome;
    private String n_matricula;

    public Student(String nome, String n_matricula){
        this.nome = nome;
        this.n_matricula = n_matricula;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String novoNome){
        this.nome = novoNome;
    }

    public String getMatricula(){
        return this.n_matricula;
    }
}
