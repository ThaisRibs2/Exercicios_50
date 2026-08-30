import java.util.Scanner;

public class MediaDeTresNotas {
    public static void main(String[] args) {
        System.out.println("Média de três notas");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double nota01 = sc.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota02 = sc.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota03 = sc.nextDouble();

        double media = (nota01 + nota02 + nota03) / 3;

        System.out.println("Média final: " + media);

        sc.close();
    }
}
