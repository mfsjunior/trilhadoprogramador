import java.util.Scanner;

/**
 * Resolução do desafio da aula 10 — Quantas de 5 pessoas são maiores de idade.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int maiores = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Idade da pessoa " + i + ": ");
            int idade = teclado.nextInt();
            if (idade >= 18) {
                maiores++;
            }
        }

        System.out.println(maiores + " pessoa(s) maior(es) de idade.");
        System.out.println((5 - maiores) + " pessoa(s) menor(es) de idade.");
        teclado.close();
    }
}
