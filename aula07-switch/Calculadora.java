import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 07 — switch.
 * Use switch quando UMA variável é comparada com vários valores fixos.
 */
public class Calculadora {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Primeiro número: ");
        double a = teclado.nextDouble();
        System.out.print("Operação (+ - * /): ");
        char operacao = teclado.next().charAt(0);
        System.out.print("Segundo número: ");
        double b = teclado.nextDouble();

        // switch clássico: cada case precisa de break, senão "cai" no próximo
        switch (operacao) {
            case '+':
                System.out.println("Resultado: " + (a + b));
                break;
            case '-':
                System.out.println("Resultado: " + (a - b));
                break;
            case '*':
                System.out.println("Resultado: " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Não existe divisão por zero.");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
                break;
            default:
                System.out.println("Operação inválida.");
        }

        // switch moderno (Java 14+): com seta, sem break e devolvendo um valor
        System.out.print("\nNota em conceito (A, B, C, D): ");
        char conceito = Character.toUpperCase(teclado.next().charAt(0));

        String descricao = switch (conceito) {
            case 'A' -> "Excelente";
            case 'B' -> "Bom";
            case 'C' -> "Regular";
            case 'D' -> "Insuficiente";
            default -> "Conceito inválido";
        };
        System.out.println("Descrição: " + descricao);

        teclado.close();
    }
}
