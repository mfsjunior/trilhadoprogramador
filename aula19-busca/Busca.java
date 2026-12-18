/**
 * Aula 19 — Busca linear e busca binária.
 * Os métodos contam quantas comparações fizeram, para a gente comparar o esforço.
 */
public class Busca {

    static int comparacoes;

    public static void main(String[] args) {
        // Matrículas JÁ ORDENADAS (a busca binária exige vetor ordenado)
        int[] matriculas = new int[1000];
        for (int i = 0; i < matriculas.length; i++) {
            matriculas[i] = 20270000 + i * 3;
        }

        int procurada = 20272985; // está perto do fim

        int posLinear = buscaLinear(matriculas, procurada);
        System.out.println("Linear:  posição " + posLinear + " em " + comparacoes + " comparações");

        int posBinaria = buscaBinaria(matriculas, procurada);
        System.out.println("Binária: posição " + posBinaria + " em " + comparacoes + " comparações");

        System.out.println("Matrícula inexistente (linear): " + buscaLinear(matriculas, 123));
    }

    // Olha um por um, do começo ao fim
    static int buscaLinear(int[] v, int alvo) {
        comparacoes = 0;
        for (int i = 0; i < v.length; i++) {
            comparacoes++;
            if (v[i] == alvo) return i;
        }
        return -1; // convenção: -1 = não encontrado
    }

    // Olha o meio e descarta a metade onde o alvo não pode estar
    static int buscaBinaria(int[] v, int alvo) {
        comparacoes = 0;
        int inicio = 0;
        int fim = v.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            comparacoes++;
            if (v[meio] == alvo) {
                return meio;
            } else if (v[meio] < alvo) {
                inicio = meio + 1; // alvo está na metade da direita
            } else {
                fim = meio - 1;    // alvo está na metade da esquerda
            }
        }
        return -1;
    }
}
