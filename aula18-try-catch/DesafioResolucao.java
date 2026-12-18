import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Resolução do desafio da aula 18 — Divisão segura.
 * Não quebra com letras no lugar de números nem com divisão por zero.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        double dividendo = lerDouble(teclado, "Dividendo: ");
        double divisor = lerDouble(teclado, "Divisor: ");

        while (divisor == 0) {
            System.out.println("O divisor não pode ser zero.");
            divisor = lerDouble(teclado, "Divisor: ");
        }

        System.out.printf("Resultado: %.2f%n", dividendo / divisor);
        teclado.close();
    }

    static double lerDouble(Scanner teclado, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return teclado.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Valor inválido. Use números (ex.: 7.5).");
                teclado.nextLine();
            }
        }
    }
}
