/**
 * Aula 22 — Código "gerado por IA" para revisar.
 * Pedido: "calcule a média das notas e conte quantos alunos tiraram 10".
 * Compila e roda, mas tem 2 erros. Você acha?
 */
public class CodigoGeradoPorIA {

    public static void main(String[] args) {
        int[] notas = {10, 7, 8, 10, 6};

        int soma = 0;
        int notasDez = 0;
        for (int i = 0; i < notas.length - 1; i++) {
            soma += notas[i];
            if (notas[i] == 10) {
                notasDez++;
            }
        }

        double media = soma / notas.length;
        System.out.println("Média: " + media);
        System.out.println("Notas 10: " + notasDez);
    }
}
