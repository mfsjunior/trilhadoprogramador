import java.util.Arrays;
import java.util.Scanner;

/**
 * Resolução do desafio da aula 11 — Trocar os negativos por zero.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.print("Digite 10 números inteiros: ");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = teclado.nextInt();
        }

        int trocados = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] < 0) {
                numeros[i] = 0;
                trocados++;
            }
        }

        System.out.println("Resultado: " + Arrays.toString(numeros));
        System.out.println(trocados + " valor(es) negativo(s) trocado(s) por zero.");
        teclado.close();
    }
}
