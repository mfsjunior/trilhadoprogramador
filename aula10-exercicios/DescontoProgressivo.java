import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 10 — Exercício resolvido 2: desconto progressivo.
 * Acima de R$ 500: 20% | acima de R$ 200: 10% | resto: sem desconto.
 * Atenção à ORDEM dos ifs: o teste mais restritivo vem primeiro.
 */
public class DescontoProgressivo {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Valor da compra: R$ ");
        double valor = teclado.nextDouble();

        double percentual;
        if (valor > 500) {
            percentual = 20;
        } else if (valor > 200) {
            percentual = 10;
        } else {
            percentual = 0;
        }

        double valorFinal = valor - valor * percentual / 100;
        System.out.printf("Desconto: %.0f%%%n", percentual);
        System.out.printf("Valor final: R$ %.2f%n", valorFinal);
        teclado.close();
    }
}
