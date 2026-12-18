import java.util.Arrays;
import java.util.Random;

/**
 * Aula 21 — Complexidade de algoritmos (Big O) na prática.
 * Em vez de fórmula, a gente CONTA operações e MEDE tempo quando a entrada cresce.
 *   O(1)      -> não depende do tamanho (acessar v[i])
 *   O(log n)  -> busca binária: dobra a entrada, +1 passo
 *   O(n)      -> busca linear: dobra a entrada, dobra o trabalho
 *   O(n^2)    -> bubble sort: dobra a entrada, QUADRUPLICA o trabalho
 */
public class Complexidade {

    public static void main(String[] args) {
        System.out.println("     n | linear O(n) | binária O(log n) | bubble O(n²)");
        System.out.println("-------+-------------+------------------+-------------");
        for (int n = 1000; n <= 16000; n *= 2) {
            int[] v = new int[n];
            for (int i = 0; i < n; i++) v[i] = i;

            long passosLinear = buscaLinear(v, n - 1);
            long passosBinaria = buscaBinaria(v, n - 1);
            long passosBubble = bubbleSortComparacoes(n);

            System.out.printf("%6d | %11d | %16d | %12d%n", n, passosLinear, passosBinaria, passosBubble);
        }

        // Tempo real: bubble sort x Arrays.sort com 20 mil números
        int n = 20000;
        Random aleatorio = new Random(42);
        int[] dados = new int[n];
        for (int i = 0; i < n; i++) dados[i] = aleatorio.nextInt(100000);

        int[] copia1 = Arrays.copyOf(dados, n);
        long inicio = System.nanoTime();
        bubbleSort(copia1);
        long tempoBubble = (System.nanoTime() - inicio) / 1_000_000;

        int[] copia2 = Arrays.copyOf(dados, n);
        inicio = System.nanoTime();
        Arrays.sort(copia2);
        long tempoSort = (System.nanoTime() - inicio) / 1_000_000;

        System.out.println("\nOrdenando " + n + " números:");
        System.out.println("Bubble sort: " + tempoBubble + " ms");
        System.out.println("Arrays.sort: " + tempoSort + " ms");
    }

    static long buscaLinear(int[] v, int alvo) {
        long passos = 0;
        for (int i = 0; i < v.length; i++) {
            passos++;
            if (v[i] == alvo) break;
        }
        return passos;
    }

    static long buscaBinaria(int[] v, int alvo) {
        long passos = 0;
        int ini = 0, fim = v.length - 1;
        while (ini <= fim) {
            passos++;
            int meio = (ini + fim) / 2;
            if (v[meio] == alvo) break;
            if (v[meio] < alvo) ini = meio + 1; else fim = meio - 1;
        }
        return passos;
    }

    // Número de comparações do bubble sort no pior caso: n(n-1)/2
    static long bubbleSortComparacoes(int n) {
        long comparacoes = 0;
        for (int passada = 0; passada < n - 1; passada++) {
            for (int i = 0; i < n - 1 - passada; i++) {
                comparacoes++;
            }
        }
        return comparacoes;
    }

    static void bubbleSort(int[] v) {
        for (int passada = 0; passada < v.length - 1; passada++) {
            for (int i = 0; i < v.length - 1 - passada; i++) {
                if (v[i] > v[i + 1]) {
                    int aux = v[i]; v[i] = v[i + 1]; v[i + 1] = aux;
                }
            }
        }
    }
}
