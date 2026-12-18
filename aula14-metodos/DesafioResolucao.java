/**
 * Resolução do desafio da aula 14 — Método que soma um vetor.
 * Bônus: um segundo método reaproveita o primeiro para calcular a média.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        int[] faltas = {2, 0, 5, 1, 3};
        System.out.println("Total de faltas: " + somarVetor(faltas));
        System.out.println("Média de faltas: " + mediaVetor(faltas));
    }

    static int somarVetor(int[] valores) {
        int soma = 0;
        for (int i = 0; i < valores.length; i++) {
            soma += valores[i];
        }
        return soma;
    }

    static double mediaVetor(int[] valores) {
        if (valores.length == 0) return 0;
        return (double) somarVetor(valores) / valores.length;
    }
}
