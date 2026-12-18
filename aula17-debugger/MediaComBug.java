/**
 * DESAFIO da aula 17 — Este programa deveria mostrar a média 7.25
 * e dizer "Aprovado". Ache os 3 bugs usando o debugger.
 * (Resolução na branch resolucoes.)
 */
public class MediaComBug {

    public static void main(String[] args) {
        int[] notas = {7, 8, 6, 8};
        int soma = 0;

        for (int i = 1; i < notas.length; i++) {
            soma += notas[i];
        }

        double media = soma / notas.length;
        System.out.println("Média: " + media);

        if (media > 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }
}
