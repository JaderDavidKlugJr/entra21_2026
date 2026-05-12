import java.util.Scanner;

public class jajajaj {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        fase1();
    }

    // ===== FASE 1 =====
    static void fase1() {
        System.out.println("\n🧙 RPG ABSURDO DO TERMINAL 🧙\n");
        System.out.println("Você acorda numa masmorra feita de papelão molhado.");
        System.out.println("Um goblin com Wi‑Fi próprio aparece.\n");

        System.out.println("O que você faz?");
        System.out.println("1 - Ataca o goblin com um mouse sem fio");
        System.out.println("2 - Oferece um PIX de 3 reais");
        System.out.println("3 - Come o goblin no almoço");
        System.out.println("4 - Começa a dançar forró agressivamente\n");

        System.out.print("Escolha (1-4): ");
        String escolha = scanner.nextLine();

        if (escolha.equals("2")) {
            System.out.println("\n✅ VOCÊ DERROTOU O GOBLIN ✅");
            System.out.println("Ele aceita o PIX e some em um grupo do zap.\n");
            fase2();
        } else {
            morreu(escolha);
            reiniciar();
        }
    }

    // ===== FASE 2 =====
    static void fase2() {
        System.out.println("\n🚪 FASE 2: O CORREDOR SUSPEITO 🚪\n");
        System.out.println("Você entra num corredor infinito.");
        System.out.println("Um segurança de shopping emerge do nada.\n");

        System.out.println("O que você faz?");
        System.out.println("1 - Corre fazendo barulho de cavalo");
        System.out.println("2 - Mostra uma carteirinha claramente falsa");
        System.out.println("3 - Grita 'É PEGADINHA, CÂMERA ESCONDIDA'");
        System.out.println("4 - Tenta passar rastejando como uma minhoca\n");

        System.out.print("Escolha (1-4): ");
        String escolha = scanner.nextLine();

        if (escolha.equals("3")) {
            finalBom();
        } else {
            System.out.println("\n💀 VOCÊ MORREU NA FASE 2 💀\n");

            switch (escolha) {
                case "1":
                    System.out.println("O segurança foi criado em sítio. Ele te alcança.");
                    break;
                case "2":
                    System.out.println("A carteirinha dizia: 'definitivamente não sou fake'.");
                    break;
                case "4":
                    System.out.println("Ele pisa em você sem perceber.");
                    break;
                default:
                    System.out.println("Escolha inválida. O segurança odeia isso.");
            }

            reiniciar();
        }
    }

    // ===== MORTE =====
    static void morreu(String escolha) {
        System.out.println("\n💀 VOCÊ MORREU 💀\n");

        switch (escolha) {
            case "1":
                System.out.println("O mouse estava descarregado. O goblin não.");
                break;
            case "3":
                System.out.println("O goblin tinha gosto de erro de compilação.");
                break;
            case "4":
                System.out.println("O goblin odeia forró. Muito.");
                break;
            default:
                System.out.println("A indecisão te matou.");
        }
    }

    // ===== REINICIAR =====
    static void reiniciar() {
        System.out.println("\nPressione ENTER para tentar de novo...");
        scanner.nextLine();
        fase1();
    }

    // ===== FINAL =====
    static void finalBom() {
        System.out.println("\n🏆 FINAL DEFINITIVO 🏆\n");
        System.out.println("O segurança entra no personagem.");
        System.out.println("A produção aparece.");
        System.out.println("Você ganha um Kwid usado e um lanche frio.");
        System.out.println("\n🎉 FIM DO JOGO 🎉");
        scanner.close();
        System.exit(0);
    }
}