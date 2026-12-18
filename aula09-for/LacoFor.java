import java.util.Scanner;

/**
 * Aula 09 — Laço for.
 * for (início; condição; passo) — use quando você sabe quantas voltas o laço vai dar.
 */
public class LacoFor {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1) Contar de 1 a 10
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2) Passo diferente: pares de 0 a 20
        for (int i = 0; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 3) Contagem regressiva
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + "... ");
        }
        System.out.println("Fim da prova!");

        // 4) Acumulador: soma de 1 a 100
        int soma = 0;
        for (int i = 1; i <= 100; i++) {
            soma += i;
        }
        System.out.println("Soma de 1 a 100 = " + soma);

        // 5) Tabuada
        System.out.print("\nTabuada de qual número? ");
        int n = teclado.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %2d = %3d%n", n, i, n * i);
        }

        // 6) Laços aninhados: triângulo de asteriscos
        System.out.println();
        for (int linha = 1; linha <= 5; linha++) {
            for (int coluna = 1; coluna <= linha; coluna++) {
                System.out.print("*");
            }
            System.out.println();
        }

        teclado.close();
    }
}
