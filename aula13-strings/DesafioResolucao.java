import java.util.Scanner;

/**
 * Resolução do desafio da aula 13 — Palíndromo.
 * Compara as pontas da palavra e vai andando para o meio.
 * Ignora maiúsculas e espaços: "Ame a ema" é palíndromo.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite uma palavra ou frase: ");
        String original = teclado.nextLine();

        String texto = original.toLowerCase().replace(" ", "");
        boolean palindromo = true;
        int inicio = 0;
        int fim = texto.length() - 1;

        while (inicio < fim) {
            if (texto.charAt(inicio) != texto.charAt(fim)) {
                palindromo = false;
                break;
            }
            inicio++;
            fim--;
        }

        System.out.println("\"" + original + "\"" + (palindromo ? " é" : " não é") + " palíndromo.");
        teclado.close();
    }
}
