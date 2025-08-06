package associacao;

public class Disciplina {
    private String nome;
    private Professor professor;

    public Disciplina(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public Professor getProfessor() {
        return this.professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public void exibirInfo() {
        System.out.println("Disciplina: " + this.getNome());
        if (this.professor != null) {
            System.out.println("Professor Responsável: " + this.professor.getNome());
        } else {
            System.out.println("Professor a definir.");
        }
    }
}