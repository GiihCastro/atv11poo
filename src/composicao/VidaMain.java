package composicao;

public class VidaMain {
    public static void main(String[] args) {
        CorpoHumano pessoa = new CorpoHumano("Alex");

        System.out.println("--- Relação de Composição ---");
        pessoa.viver();
    }
}