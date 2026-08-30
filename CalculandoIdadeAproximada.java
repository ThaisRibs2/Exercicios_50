import java.util.Scanner;

public class CalculandoIdadeAproximada {
    public static void main(String[] args) {
        System.out.println("Calculando idade aproximada");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o ano de nascimento: ");
        int anoNascimento = sc.nextInt();

        int anoAtual = 2026;
        int idadeAproximada = anoAtual - anoNascimento;

        System.out.println("Idade aproximada: " + idadeAproximada + " anos");

        sc.close();
    }
}
