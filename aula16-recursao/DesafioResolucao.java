/**
 * Resolução do desafio da aula 16 — Potência recursiva.
 * base^expoente = base * base^(expoente - 1), e base^0 = 1.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        System.out.println("2^10 = " + potencia(2, 10));
        System.out.println("3^4 = " + potencia(3, 4));
        System.out.println("7^0 = " + potencia(7, 0));
    }

    static long potencia(long base, int expoente) {
        if (expoente == 0) return 1;                  // caso base
        return base * potencia(base, expoente - 1);   // passo recursivo
    }
}
