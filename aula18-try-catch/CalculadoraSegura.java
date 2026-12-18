import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 18 — Momento de refatoração.
 * A Calculadora.java da aula 7 fechava sozinha quando alguém digitava uma letra.
 * Aqui cada nextDouble virou lerDouble, o método seguro desta aula. As contas não mudaram.
 */
public class CalculadoraSegura {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        double a = lerDouble(teclado, "Primeiro número: ");
        System.out.print("Operação (+ - * /): ");
        char operacao = teclado.next().charAt(0);
        double b = lerDouble(teclado, "Segundo número: ");

        String resultado = switch (operacao) {
            case '+' -> "Resultado: " + (a + b);
            case '-' -> "Resultado: " + (a - b);
            case '*' -> "Resultado: " + (a * b);
            case '/' -> (b == 0) ? "Não existe divisão por zero." : "Resultado: " + (a / b);
            default -> "Operação inválida.";
        };
        System.out.println(resultado);

        teclado.close();
    }

    static double lerDouble(Scanner teclado, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return teclado.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Valor inválido. Use números (ex.: 7.5).");
                teclado.nextLine(); // descarta o que foi digitado errado
            }
        }
    }
}
