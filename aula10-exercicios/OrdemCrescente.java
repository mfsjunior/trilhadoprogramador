import java.util.Scanner;

/**
 * Aula 10 — Exercício resolvido 1: três números em ordem crescente.
 * Estratégia: trocar pares fora de ordem, três comparações resolvem.
 */
public class OrdemCrescente {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Três números: ");
        int a = teclado.nextInt();
        int b = teclado.nextInt();
        int c = teclado.nextInt();
        int aux;

        if (a > b) { aux = a; a = b; b = aux; }
        if (a > c) { aux = a; a = c; c = aux; }
        if (b > c) { aux = b; b = c; c = aux; }

        System.out.println("Ordem crescente: " + a + " " + b + " " + c);
        teclado.close();
    }
}
