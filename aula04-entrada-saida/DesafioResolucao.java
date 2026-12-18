import java.util.Locale;
import java.util.Scanner;

/**
 * Resolução do desafio da aula 04 — Celsius para Fahrenheit.
 * Fórmula: F = C * 1.8 + 32
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Temperatura em Celsius: ");
        double celsius = teclado.nextDouble();

        double fahrenheit = celsius * 1.8 + 32;

        System.out.printf("%.1f °C = %.1f °F%n", celsius, fahrenheit);
        teclado.close();
    }
}
