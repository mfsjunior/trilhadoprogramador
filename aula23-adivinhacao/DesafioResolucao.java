import java.util.Scanner;

/**
 * Resolução do desafio da aula 23 — Agora o COMPUTADOR adivinha.
 * Você pensa em um número de 1 a 100 e responde: maior (+), menor (-) ou certo (=).
 * O computador usa busca binária: sempre chuta o meio do intervalo que sobrou.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int minimo = 1;
        int maximo = 100;
        int tentativas = 0;

        System.out.println("Pense em um número de 1 a 100.");
        System.out.println("Responda: + (é maior), - (é menor) ou = (acertou)");

        while (minimo <= maximo) {
            int chute = (minimo + maximo) / 2;
            tentativas++;
            System.out.print("É " + chute + "? ");
            String resposta = teclado.next();

            if (resposta.equals("=")) {
                System.out.println("Acertei em " + tentativas + " tentativas!");
                teclado.close();
                return;
            } else if (resposta.equals("+")) {
                minimo = chute + 1;
            } else if (resposta.equals("-")) {
                maximo = chute - 1;
            } else {
                System.out.println("Use +, - ou =");
                tentativas--;
            }
        }
        System.out.println("Hum... alguma resposta não bateu. Vamos de novo?");
        teclado.close();
    }
}
