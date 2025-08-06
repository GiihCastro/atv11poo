package agregacao;

public class EmpresaMain {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("Giih", "Desenvolvedora");
        Funcionario f2 = new Funcionario("Maria Souza", "Gerente de Projetos");

        Departamento ti = new Departamento("Tecnologia da Informação");
        ti.adicionaFuncionario(f1);
        ti.adicionaFuncionario(f2);

        System.out.println("--- Relação de Agregação ---");
        ti.listarFuncionarios();
    }
}