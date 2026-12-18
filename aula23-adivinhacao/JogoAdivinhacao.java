import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * Aula 23 — Projeto: jogo de adivinhação.
 * O computador sorteia um número de 1 a 100 e você tem 7 tentativas.
 * Por que 7? Com a estratégia da busca binária (aula 19), 7 chutes bastam
 * para achar qualquer número de 1 a 100, porque 2^7 = 128.
 */
public class JogoAdivinhacao {

    static final int MINIMO = 1;
    static final int MAXIMO = 100;
    static final int MAX_TENTATIVAS = 7;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random sorteio = new Random();
        String jogarDeNovo;

        do {
            int secreto = sorteio.nextInt(MAXIMO - MINIMO + 1) + MINIMO;
            boolean acertou = jogarRodada(teclado, secreto);

            if (acertou) {
                System.out.println("Parabéns, você acertou!");
            } else {
                System.out.println("Acabaram as tentativas. O número era " + secreto + ".");
            }

            System.out.print("\nJogar de novo? (s/n) ");
            jogarDeNovo = teclado.next();
        } while (jogarDeNovo.equalsIgnoreCase("s"));

        System.out.println("Obrigado por jogar!");
        teclado.close();
    }

    static boolean jogarRodada(Scanner teclado, int secreto) {
        System.out.println("\nPensei em um número de " + MINIMO + " a " + MAXIMO + ".");
        for (int tentativa = 1; tentativa <= MAX_TENTATIVAS; tentativa++) {
            int chute = lerChute(teclado, tentativa);
            if (chute == secreto) {
                System.out.println("Acertou na tentativa " + tentativa + "!");
                return true;
            }
            System.out.println(chute < secreto ? "É MAIOR que " + chute : "É MENOR que " + chute);
        }
        return false;
    }

    static int lerChute(Scanner teclado, int tentativa) {
        while (true) {
            System.out.print("Tentativa " + tentativa + "/" + MAX_TENTATIVAS + ": ");
            try {
                int chute = teclado.nextInt();
                if (chute >= MINIMO && chute <= MAXIMO) return chute;
                System.out.println("Digite um número de " + MINIMO + " a " + MAXIMO + ".");
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números.");
                teclado.nextLine();
            }
        }
    }
}
