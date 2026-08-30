import java.util.Scanner;

public class ProdutoComprado {
    public static void main(String[] args) {
        System.out.println("Produto comprado");

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nomeProduto = sc.nextLine();

        System.out.print("Digite o valor unitário: ");
        double valorUnitario = sc.nextDouble();

        System.out.print("Digite a quantidade comprada: ");
        int quantidade = sc.nextInt();

        double valorTotal = valorUnitario * quantidade;

        System.out.println("Produto: " + nomeProduto);
        System.out.println("Valor total da compra: R$ " + valorTotal);

        sc.close();
    }
}
