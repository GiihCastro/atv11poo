package associacao;

public class EscolaMain {
    public static void main(String[] args) {
        Professor prof = new Professor("Prof. Rebeca");
        Disciplina disc = new Disciplina("POO");

        disc.setProfessor(prof);

        System.out.println("--- Relação de Associação ---");
        disc.exibirInfo();
    }
}