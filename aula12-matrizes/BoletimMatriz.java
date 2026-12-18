/**
 * Aula 12 — Matrizes (vetor de vetores).
 * Boletim: cada LINHA é um aluno e cada COLUNA é uma prova.
 * As notas já vêm preenchidas para a gente focar nos laços aninhados.
 */
public class BoletimMatriz {

    public static void main(String[] args) {
        String[] alunos = {"Ana", "Bruno", "Carla", "Diego", "Elisa"};
        double[][] notas = {
            {8.0, 7.5, 9.0},
            {5.0, 6.0, 4.5},
            {9.5, 9.0, 10.0},
            {6.5, 7.0, 7.5},
            {3.0, 5.5, 6.0}
        };

        // notas.length = número de linhas | notas[0].length = número de colunas
        System.out.println("Aluno     P1    P2    P3    Média");
        for (int linha = 0; linha < notas.length; linha++) {
            double soma = 0;
            System.out.printf("%-8s", alunos[linha]);
            for (int coluna = 0; coluna < notas[linha].length; coluna++) {
                System.out.printf("%6.1f", notas[linha][coluna]);
                soma += notas[linha][coluna];
            }
            System.out.printf("%9.2f%n", soma / notas[linha].length);
        }

        // Média de cada PROVA: agora o laço de fora percorre as colunas
        System.out.printf("%-8s", "Média");
        for (int coluna = 0; coluna < notas[0].length; coluna++) {
            double soma = 0;
            for (int linha = 0; linha < notas.length; linha++) {
                soma += notas[linha][coluna];
            }
            System.out.printf("%6.1f", soma / notas.length);
        }
        System.out.println();

        // Maior nota da matriz e onde ela está
        int linhaMaior = 0, colunaMaior = 0;
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                if (notas[i][j] > notas[linhaMaior][colunaMaior]) {
                    linhaMaior = i;
                    colunaMaior = j;
                }
            }
        }
        System.out.println("\nMaior nota: " + notas[linhaMaior][colunaMaior]
                + " (" + alunos[linhaMaior] + ", prova " + (colunaMaior + 1) + ")");
    }
}
