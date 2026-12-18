/**
 * Aula 17 — Parte 2: bugs de LÓGICA.
 * Este código COMPILA e RODA, mas o resultado está errado.
 * Use o debugger (breakpoint + passo a passo) para achar os 3 bugs.
 *
 * O que ele deveria fazer:
 *   1) mostrar os números de 0 a 10 dizendo se são pares ou ímpares (com while);
 *   2) mostrar de novo, de 0 a 10, com do-while;
 *   3) mostrar de novo, de 0 a 10, com for.
 */
public class CodigoComBugs {

    public static void main(String[] args) {
        int contador = 0;

        System.out.println("--- while ---");
        while (contador <= 10) {
            System.out.println(contador + (contador % 2 == 0 ? " par" : " ímpar"));
            contador++;
        }

        System.out.println("--- do-while ---");
        // BUG 1: esqueceu de zerar o contador; ele já vale 11
        do {
            System.out.println(contador + (contador % 2 == 0 ? " par" : " ímpar"));
            contador++;
        } while (contador <= 10);

        System.out.println("--- for ---");
        // BUG 2: condição invertida (i > 10 já é falso na primeira volta)
        for (int i = 0; i > 10; i++) {
            // BUG 3: imprime 'contador' em vez de 'i'
            System.out.println(contador + (i % 2 == 0 ? " par" : " ímpar"));
        }
    }
}
