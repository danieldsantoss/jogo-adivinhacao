import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String jogarDeNovo = "s";

        while (jogarDeNovo.equalsIgnoreCase("s")) {
            int secreto = random.nextInt(100) + 1; // de 1 a 100
            int tentativas = 0;
            int palpite = 0;

            System.out.println("\nPensei em um numero de 1 a 100. Tente adivinhar!");

            while (palpite != secreto) {
                System.out.print("Palpite: ");
                try {
                    palpite = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Isso nao e um numero.");
                    continue;
                }
                tentativas++;

                if (palpite < secreto) {
                    System.out.println("O numero secreto e maior.");
                } else if (palpite > secreto) {
                    System.out.println("O numero secreto e menor.");
                }
            }

            System.out.println("Acertou em " + tentativas + " tentativas!");
            System.out.print("Jogar de novo? (s/n): ");
            jogarDeNovo = sc.nextLine().trim();
        }
        sc.close();
    }
}
