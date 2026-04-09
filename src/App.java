import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        menuJogoDaForca();

        System.out.print("Digite a palavra: ");
        String palavra = scanner.nextLine().toLowerCase();

        limparTela();

        System.out.print("Quantas vidas terá o jogador: ");
        int vidaJogador = Integer.parseInt(scanner.nextLine());

        ArrayList<Character> palavraChar = new ArrayList<>();
        ArrayList<Character> palavraJogador = new ArrayList<>();

        for (int i = 0; i < palavra.length(); i++) {
            palavraChar.add(i, palavra.charAt(i));
            palavraJogador.add('_');
        }

        menuJogoDaForca();
        System.out.println("A palavra contém " + palavraChar.size() + " letra(s)");

        int letrasAcertadas = 0;
        int letrasRestantes = palavraChar.size();
        int letrasErradas = 0;

        while (vidaJogador != 0) {

            menuProgresso(vidaJogador, letrasAcertadas, letrasRestantes, letrasErradas, palavraJogador);

            System.out.print("Digite uma letra: ");
            char chute = scanner.next().toLowerCase().charAt(0);

            for (int i = 0; i < palavraChar.size(); i++) {
                if (palavraChar.get(i).equals(chute)) {
                    palavraJogador.set(i, chute);
                    letrasAcertadas++;
                }
            }

            if (palavraChar.contains(chute)) {
                System.out.printf("\nParábens a palavra contém a letra \"%s\".%n%n", chute);
            } else {
                System.out.printf("\nNão tem a letra \"%s\" Perdeu uma vida %n%n", chute);
                vidaJogador--;
                letrasErradas++;
            }

            letrasRestantes = palavraChar.size() - letrasAcertadas;

            if (vidaJogador > 0 && letrasRestantes == 0) {
                break;
            }

        }

        System.out.println("==============");

        if (vidaJogador > 0) {
            System.out.println("Parabéns você ganhou!!!");
        } else {
            System.out.println("Infelizmente você não ganhou.");
        }

        menuResultado(vidaJogador, letrasAcertadas, letrasRestantes, letrasErradas, palavraChar);

        scanner.close();
    }

    static void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
        }
    }

    static void menuJogoDaForca() {
        System.out.println("=======================");
        System.out.println("          Menu");
        System.out.println("    ==JOGO DA FORCA==\n");
    }

    static void menuProgresso(int vidaJogador, int letrasAcertadas, int letrasRestantes,
            int letrasErradas, ArrayList<Character> palavraJogador) {
        System.out.println("=========");
        System.out.println("PROGRESSO: ");
        System.out.printf("Vidas restantes: %d vida(s) \n", vidaJogador);
        System.out.println("Letras Acertadas: " + letrasAcertadas);
        System.out.println("Letras Restantes: " + letrasRestantes);
        System.out.println("Letras Erradas: " + letrasErradas);
        for (Character p : palavraJogador) {
            System.out.print(p + " ");
        }
        System.out.println("\n\n=========\n");
    }

    static void menuResultado(int vidaJogador, int letrasAcertadas, int letrasRestantes, int letrasErradas,
            ArrayList<Character> palavraChar) {
        System.out.println("=========");
        System.out.println("Resultado: ");
        System.out.printf("Vidas restantes: %d vida(s) \n", vidaJogador);
        System.out.println("Letras Acertadas: " + letrasAcertadas);
        System.out.println("Letras Restantes: " + letrasRestantes);
        System.out.println("Letras Erradas: " + letrasErradas);
        System.out.print("A palavra era: ");
        for (Character p : palavraChar) {
            System.out.print(p + "");
        }
        System.out.println("\n=========\n");
    }

}
