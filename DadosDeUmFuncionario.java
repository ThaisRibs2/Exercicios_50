import java.util.Scanner;

public class DadosDeUmFuncionario {
    public static void main(String[] args) {
        System.out.println("Dados de um funcionário");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do funcionário: ");
        String nome = sc.nextLine();

        System.out.print("Digite o cargo: ");
        String cargo = sc.nextLine();

        System.out.print("Digite o salário: ");
        double salario = sc.nextDouble();

        System.out.print("O funcionário está ativo? (true/false): ");
        boolean ativo = sc.nextBoolean();

        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + salario);
        System.out.println("Ativo: " + (ativo ? "Sim" : "Não"));

        sc.close();
    }
}
