/**
 * Aula 16 — Recursão: um método que chama a si mesmo.
 * Toda recursão precisa de:
 *   1) CASO BASE: quando parar;
 *   2) PASSO RECURSIVO: chamar a si mesmo com um problema MENOR.
 */
public class Recursao {

    public static void main(String[] args) {
        contagemRegressiva(5);

        System.out.println("5! = " + fatorial(5));
        System.out.println("fibonacci(10) = " + fibonacci(10));

        int[] notas = {7, 8, 5, 10};
        System.out.println("Soma recursiva das notas: " + somar(notas, 0));

        // Mostra a pilha de chamadas do fatorial
        fatorialExplicado(4, "");
    }

    static void contagemRegressiva(int n) {
        if (n == 0) {                 // caso base
            System.out.println("Fim!");
            return;
        }
        System.out.print(n + " ");
        contagemRegressiva(n - 1);    // problema menor
    }

    static long fatorial(int n) {
        if (n <= 1) return 1;         // caso base
        return n * fatorial(n - 1);   // 5! = 5 * 4!
    }

    static int fibonacci(int n) {
        if (n <= 1) return n;         // fib(0) = 0, fib(1) = 1
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Soma do índice i até o fim do vetor
    static int somar(int[] v, int i) {
        if (i == v.length) return 0;
        return v[i] + somar(v, i + 1);
    }

    static long fatorialExplicado(int n, String recuo) {
        System.out.println(recuo + "fatorial(" + n + ") chamado");
        long resultado = (n <= 1) ? 1 : n * fatorialExplicado(n - 1, recuo + "   ");
        System.out.println(recuo + "fatorial(" + n + ") devolve " + resultado);
        return resultado;
    }

    // SEM caso base = StackOverflowError (a pilha de chamadas estoura):
    // static int infinito(int n) { return infinito(n + 1); }
}
