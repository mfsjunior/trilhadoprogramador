/**
 * Aula 05 — Operadores aritméticos, relacionais e lógicos.
 * Cada grupo de operadores fica em um método separado para facilitar a explicação.
 */
public class Operadores {

    public static void main(String[] args) {
        operadoresAritmeticos(10, 3);
        operadoresRelacionais(7.5, 7.0);
        operadoresLogicos(8.0, 80);
        incrementoEAtribuicao(5);
        precedencia(10, 5, 2);
    }

    static void operadoresAritmeticos(int a, int b) {
        System.out.println("\n=== ARITMÉTICOS (a = " + a + ", b = " + b + ") ===");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b) + "   (divisão inteira)");
        System.out.println("a % b = " + (a % b) + "   (resto da divisão)");
    }

    static void operadoresRelacionais(double media, double minimo) {
        System.out.println("\n=== RELACIONAIS (media = " + media + ", minimo = " + minimo + ") ===");
        System.out.println("media >  minimo: " + (media > minimo));
        System.out.println("media <  minimo: " + (media < minimo));
        System.out.println("media >= minimo: " + (media >= minimo));
        System.out.println("media == minimo: " + (media == minimo));
        System.out.println("media != minimo: " + (media != minimo));
    }

    static void operadoresLogicos(double media, int frequencia) {
        System.out.println("\n=== LÓGICOS (media = " + media + ", frequência = " + frequencia + "%) ===");
        boolean notaOk = media >= 7.0;
        boolean presencaOk = frequencia >= 75;

        System.out.println("Nota ok E presença ok (&&): " + (notaOk && presencaOk));
        System.out.println("Nota ok OU presença ok (||): " + (notaOk || presencaOk));
        System.out.println("NÃO nota ok (!): " + (!notaOk));

        System.out.println("\nTabela verdade do &&:");
        System.out.println("V && V = " + (true && true));
        System.out.println("V && F = " + (true && false));
        System.out.println("F && V = " + (false && true));
        System.out.println("F && F = " + (false && false));
    }

    static void incrementoEAtribuicao(int n) {
        System.out.println("\n=== INCREMENTO E ATRIBUIÇÃO (n = " + n + ") ===");
        System.out.println("n++ mostra " + (n++) + " e depois n vale " + n);
        System.out.println("++n soma antes e mostra " + (++n));
        n += 10;
        System.out.println("n += 10 -> " + n);
        n *= 2;
        System.out.println("n *= 2  -> " + n);
    }

    static void precedencia(int a, int b, int c) {
        System.out.println("\n=== PRECEDÊNCIA ===");
        System.out.println(a + " + " + b + " * " + c + " = " + (a + b * c));
        System.out.println("(" + a + " + " + b + ") * " + c + " = " + ((a + b) * c));
        System.out.println("true || false && false = " + (true || false && false));
        System.out.println("(true || false) && false = " + ((true || false) && false));
    }
}
