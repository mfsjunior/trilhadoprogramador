/**
 * Resolução do desafio da aula 17 — MediaComBug corrigido.
 *   Bug 1: o for começava em 1 e pulava a primeira nota  -> começar em 0
 *   Bug 2: soma / notas.length é divisão INTEIRA (dava 5) -> converter para double
 *   Bug 3: média 7.0 deve aprovar, mas o teste era > 7     -> usar >= 7
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        int[] notas = {7, 8, 6, 8};
        int soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        double media = (double) soma / notas.length;
        System.out.println("Média: " + media);

        if (media >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }
}
