package composicao;

public class Coracao {
    private int ritmoCardiaco;

    public Coracao() {
        this.ritmoCardiaco = 70;
    }

    public void bater() {
        System.out.println("Coração batendo a " + this.ritmoCardiaco + " bpm.");
    }
}