import java.util.Scanner;

public class SalarioPorHora {
    public static void main(String[] args) {
        System.out.println("Salário por hora");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da hora trabalhada: ");
        double valorHora = sc.nextDouble();

        System.out.print("Digite quantas horas foram trabalhadas no mês: ");
        double horasTrabalhadas = sc.nextDouble();

        double salarioBruto = valorHora * horasTrabalhadas;

        System.out.println("Salário bruto: R$ " + salarioBruto);

        sc.close();
    }
}
