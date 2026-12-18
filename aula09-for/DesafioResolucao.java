/**
 * Resolução do desafio da aula 09 — Os 15 primeiros números de Fibonacci.
 * Cada número é a soma dos dois anteriores: 0, 1, 1, 2, 3, 5, 8...
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        int anterior = 0;
        int atual = 1;

        System.out.print(anterior + " " + atual + " ");
        for (int i = 3; i <= 15; i++) {
            int proximo = anterior + atual;
            System.out.print(proximo + " ");
            anterior = atual;
            atual = proximo;
        }
        System.out.println();
    }
}
