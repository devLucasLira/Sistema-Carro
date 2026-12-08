import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Carro meucarro = new Carro();
        scanner.useDelimiter("\\n");
        int opcao = -1;

        do {
            System.out.println("=============== PAINEL DO CARRO ===============");
            System.out.println("Escolha uma opcao: ");
            System.out.println("1 - Ligar o carro");
            System.out.println("2 - Desligar o carro");
            System.out.println("3 - Acelerar o carro");
            System.out.println("4 - desacelerar o carro");
            System.out.println("5 - Virar a direita");
            System.out.println("6 - Virar a esquerda");
            System.out.println("7 - Verificar a velocidade do carro");
            System.out.println("8 - Aumentar a marcha do carro");
            System.out.println("9 - diminuir a marcha do carro");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> meucarro.ligar();
                case 2 -> meucarro.desligar();
                case 3 -> meucarro.acelerar();
                case 4 -> meucarro.desacelerar();
                case 5 -> meucarro.virar("direita");
                case 6 -> meucarro.virar("esquerda");
                case 7 -> System.out.println("Voce está a: " + meucarro.verificarVelocidade() +"km/h");
                case 8 -> meucarro.aumentarMarcha();
                case 9 -> meucarro.diminuirMarcha();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção invalida, digite novamente!");

            }

        }while (true);
    }

    }
