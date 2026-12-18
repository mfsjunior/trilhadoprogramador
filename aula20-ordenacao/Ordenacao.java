import java.util.Arrays;

/**
 * Aula 20 — Ordenação: bubble sort, selection sort e insertion sort.
 * Cada método trabalha numa CÓPIA do vetor e mostra o estado após cada passada.
 */
public class Ordenacao {

    public static void main(String[] args) {
        int[] notas = {7, 3, 9, 1, 6};

        bubbleSort(Arrays.copyOf(notas, notas.length));
        selectionSort(Arrays.copyOf(notas, notas.length));
        insertionSort(Arrays.copyOf(notas, notas.length));

        // Na vida real, use o que o Java já oferece
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        System.out.println("\nArrays.sort: " + Arrays.toString(copia));
    }

    // Compara vizinhos e troca; o maior "borbulha" para o fim a cada passada
    static void bubbleSort(int[] v) {
        System.out.println("=== BUBBLE SORT ===");
        for (int passada = 0; passada < v.length - 1; passada++) {
            boolean trocou = false;
            for (int i = 0; i < v.length - 1 - passada; i++) {
                if (v[i] > v[i + 1]) {
                    int aux = v[i];
                    v[i] = v[i + 1];
                    v[i + 1] = aux;
                    trocou = true;
                }
            }
            System.out.println("Passada " + (passada + 1) + ": " + Arrays.toString(v));
            if (!trocou) break; // já está ordenado: para antes
        }
    }

    // Acha o menor do resto e coloca na posição certa
    static void selectionSort(int[] v) {
        System.out.println("=== SELECTION SORT ===");
        for (int i = 0; i < v.length - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[menor]) menor = j;
            }
            int aux = v[i];
            v[i] = v[menor];
            v[menor] = aux;
            System.out.println("Passada " + (i + 1) + ": " + Arrays.toString(v));
        }
    }

    // Como organizar cartas na mão: pega o próximo e encaixa na parte já ordenada
    static void insertionSort(int[] v) {
        System.out.println("=== INSERTION SORT ===");
        for (int i = 1; i < v.length; i++) {
            int atual = v[i];
            int j = i - 1;
            while (j >= 0 && v[j] > atual) {
                v[j + 1] = v[j]; // empurra para a direita
                j--;
            }
            v[j + 1] = atual;
            System.out.println("Passada " + i + ": " + Arrays.toString(v));
        }
    }
}
