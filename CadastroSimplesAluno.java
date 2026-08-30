import java.util.Scanner;

public class CadastroSimplesAluno {
    public static void main(String[] args) {
        System.out.println("Cadastro simples de aluno");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Digite a idade do aluno: ");
        int idade = sc.nextInt();

        System.out.print("Digite a nota final do aluno: ");
        double notaFinal = sc.nextDouble();

        System.out.println("O aluno " + nome + ", de " + idade + " anos, obteve nota final " + notaFinal + ".");

        sc.close();
    }
}
