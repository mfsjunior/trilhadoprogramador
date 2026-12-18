/**
 * Resolução do desafio da aula 12 — Diagonais de uma matriz 3x3.
 * Diagonal principal: linha == coluna.
 * Diagonal secundária: linha + coluna == tamanho - 1.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int somaPrincipal = 0;
        int somaSecundaria = 0;
        for (int i = 0; i < m.length; i++) {
            somaPrincipal += m[i][i];
            somaSecundaria += m[i][m.length - 1 - i];
        }

        System.out.println("Soma da diagonal principal: " + somaPrincipal);   // 1 + 5 + 9 = 15
        System.out.println("Soma da diagonal secundária: " + somaSecundaria); // 3 + 5 + 7 = 15
    }
}
