import java.util.Scanner;

public class ConversorDeMetros {
    public static void main(String[] args) {
        System.out.println("Conversor de metros");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma medida em metros: ");
        double metros = sc.nextDouble();

        double centimetros = metros * 100;

        System.out.println(metros + " metros equivalem a " + centimetros + " centímetros.");

        sc.close();
    }
}
