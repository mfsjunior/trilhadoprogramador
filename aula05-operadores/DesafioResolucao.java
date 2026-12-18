import java.util.Locale;
import java.util.Scanner;

/**
 * Resolução do desafio da aula 05 — Mensalidade com desconto e parcelas.
 * Lê o valor da mensalidade, aplica 10% de desconto e divide em 3 parcelas.
 * Mostra também se o valor final ficou abaixo de R$ 1000 (operador relacional).
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Valor da mensalidade: R$ ");
        double valor = teclado.nextDouble();

        double desconto = valor * 10 / 100;
        double valorFinal = valor - desconto;
        double parcela = valorFinal / 3;

        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Valor final: R$ %.2f%n", valorFinal);
        System.out.printf("3 parcelas de R$ %.2f%n", parcela);
        System.out.println("Abaixo de R$ 1000? " + (valorFinal < 1000));

        teclado.close();
    }
}
