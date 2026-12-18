/**
 * Resolução do desafio da aula 03 — Trocar os valores de A e B.
 * Truque: uma variável auxiliar guarda o valor antigo de A.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        int a = 10;
        int b = 25;
        System.out.println("Antes:  A = " + a + ", B = " + b);

        int auxiliar = a; // guarda o 10
        a = b;            // A recebe 25
        b = auxiliar;     // B recebe o 10 guardado

        System.out.println("Depois: A = " + a + ", B = " + b);
    }
}
