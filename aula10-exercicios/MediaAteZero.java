import java.util.Scanner;

/**
 * Aula 10 — Exercício resolvido 3: média dos números até digitar 0.
 * Combina laço, acumulador, contador e um if para evitar divisão por zero.
 */
public class MediaAteZero {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int soma = 0;
        int quantidade = 0;

        System.out.print("Digite números inteiros (0 para terminar): ");
        int numero = teclado.nextInt();
        while (numero != 0) {
            soma += numero;
            quantidade++;
            numero = teclado.nextInt();
        }

        if (quantidade == 0) {
            System.out.println("Nenhum número digitado.");
        } else {
            double media = (double) soma / quantidade;
            System.out.printf("Média de %d números: %.2f%n", quantidade, media);
        }
        teclado.close();
    }
}
