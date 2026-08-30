import java.util.Scanner;

public class ApresentacaoUsuario {
    public static void main(String[] args) {
        System.out.println("Apresentação do usuário");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        sc.nextLine(); // limpa o buffer

        System.out.print("Digite sua cidade: ");
        String cidade = sc.nextLine();

        System.out.println("Olá! Meu nome é " + nome + ", tenho " + idade + " anos e moro em " + cidade + ".");

        sc.close();
    }
}
