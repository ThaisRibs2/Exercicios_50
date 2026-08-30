import java.util.Scanner;

public class Temperatura {
    public static void main(String[] args) {
        System.out.println("Temperatura");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println(celsius + "°C equivalem a " + fahrenheit + "°F");

        sc.close();
    }
}
