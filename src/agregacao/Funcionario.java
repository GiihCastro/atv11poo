package agregacao;

public class Funcionario {
    private String nome;
    private String cargo;

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    public String getNome() {
        return this.nome;
    }

    @Override
    public String toString() {
        return "Funcionario[Nome=" + this.nome + ", Cargo=" + this.cargo + "]";
    }
}
