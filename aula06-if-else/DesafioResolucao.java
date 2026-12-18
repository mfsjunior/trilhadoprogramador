import java.util.Scanner;

/**
 * Resolução do desafio da aula 06 — Ano bissexto.
 * Regra: divisível por 4 E não divisível por 100, OU divisível por 400.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um ano: ");
        int ano = teclado.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
            System.out.println(ano + " é bissexto.");
        } else {
            System.out.println(ano + " não é bissexto.");
        }

        teclado.close();
    }
}
