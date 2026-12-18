/**
 * Aula 17 — Versão corrigida de CodigoComBugs.java.
 */
public class CodigoCorrigido {

    public static void main(String[] args) {
        int contador = 0;

        System.out.println("--- while ---");
        while (contador <= 10) {
            System.out.println(contador + (contador % 2 == 0 ? " par" : " ímpar"));
            contador++;
        }

        System.out.println("--- do-while ---");
        contador = 0; // CORREÇÃO 1
        do {
            System.out.println(contador + (contador % 2 == 0 ? " par" : " ímpar"));
            contador++;
        } while (contador <= 10);

        System.out.println("--- for ---");
        for (int i = 0; i <= 10; i++) {                                // CORREÇÃO 2
            System.out.println(i + (i % 2 == 0 ? " par" : " ímpar"));  // CORREÇÃO 3
        }
    }
}
