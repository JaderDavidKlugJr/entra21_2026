import java.util.Scanner;

public class Resort {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite a quantidade de diárias: ");
        int quantidade = scanner.nextInt();

        int categoria = 0; 
        double valorDiaria = 0;
        double valorTotal;

        if (idade >= 0 && idade <= 10) {
            categoria = 1;
        } else if (idade <= 59) {
            categoria = 2;
        } else if (idade >= 60) {
            categoria = 3;
        }

        
    switch (categoria) {
        case 1:
            System.out.println("Categoria: Criança");
            valorDiaria = 500.12;
            break;

    case 2:
        System.out.println("Categoria: Adulto");
        valorDiaria = 1000.14;
            break;

    case 3:
        System.out.println("Categoria: Idoso");
        valorDiaria = 700.25;
            break;

    default:
        System.out.println("Idade inválida");
        scanner.close();
            return;
        }
        valorTotal = valorDiaria * quantidade;

        System.out.printf("Valor total das diárias: R$ %.2f%n", valorTotal);

        if (valorTotal > 3000) {
            System.out.println("Cliente Fiel");
        } else {
            System.out.println("Evoluir na fidelidade");
        }

        scanner.close();
    }
}
