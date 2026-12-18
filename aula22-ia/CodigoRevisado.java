/**
 * Aula 22 — Versão revisada.
 *   Erro 1: o laço ia até length - 1 e ignorava a última nota.
 *   Erro 2: soma / notas.length era divisão inteira (8.2 virava 8.0).
 * Valores esperados: média 8.2 e duas notas 10.
 */
public class CodigoRevisado {

    public static void main(String[] args) {
        int[] notas = {10, 7, 8, 10, 6};

        int soma = 0;
        int notasDez = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
            if (notas[i] == 10) {
                notasDez++;
            }
        }

        double media = (double) soma / notas.length;
        System.out.println("Média: " + media);
        System.out.println("Notas 10: " + notasDez);
    }
}
