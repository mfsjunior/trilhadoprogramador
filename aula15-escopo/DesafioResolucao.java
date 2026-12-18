/**
 * Resolução do desafio da aula 15 — Quantos alunos ficaram acima da média.
 * Dois métodos: um calcula a média e o outro usa esse resultado.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        double[] notas = {8.0, 5.5, 9.0, 6.0, 7.5};
        double media = media(notas);
        System.out.printf("Média da turma: %.2f%n", media);
        System.out.println("Acima da média: " + contarAcimaDe(notas, media));
    }

    static double media(double[] notas) {
        double soma = 0;
        for (double n : notas) { // for-each: percorre cada elemento
            soma += n;
        }
        return soma / notas.length;
    }

    static int contarAcimaDe(double[] notas, double limite) {
        int contador = 0;
        for (double n : notas) {
            if (n > limite) contador++;
        }
        return contador;
    }
}
