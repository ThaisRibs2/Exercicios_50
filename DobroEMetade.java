import java.util.Scanner;

public class DobroEMetade {
    public static void main(String[] args) {
        System.out.println("Dobro e metade");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero = sc.nextDouble();

        double dobro = numero * 2;
        double metade = numero / 2;

        System.out.println("Dobro: " + dobro);
        System.out.println("Metade: " + metade);

        sc.close();
    }
}
