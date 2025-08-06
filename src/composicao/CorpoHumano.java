package composicao;

public class CorpoHumano {
    private String nomeDono;
    private final Coracao coracao;

    public CorpoHumano(String nomeDono) {
        this.nomeDono = nomeDono;
        this.coracao = new Coracao();
    }

    public void viver() {
        System.out.println("O corpo de " + this.nomeDono + " está vivo.");
        this.coracao.bater();
    }
}