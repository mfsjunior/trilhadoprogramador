import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 04 — Entrada e saída de dados com Scanner.
 */
public class EntradaSaida {

    public static void main(String[] args) {
        // Locale.US faz o Scanner aceitar 8.5 (ponto) como decimal
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Nome do aluno: ");
        String nome = teclado.nextLine();      // lê a linha inteira

        System.out.print("Idade: ");
        int idade = teclado.nextInt();         // lê um inteiro
        teclado.nextLine();                    // ARMADILHA: consome o Enter que sobrou

        System.out.print("Curso: ");
        String curso = teclado.nextLine();

        System.out.print("Nota 1: ");
        double nota1 = teclado.nextDouble();
        System.out.print("Nota 2: ");
        double nota2 = teclado.nextDouble();

        double media = (nota1 + nota2) / 2;

        // printf formata a saída: %s texto, %d inteiro, %.2f decimal com 2 casas
        System.out.println();
        System.out.printf("Aluno: %s (%d anos)%n", nome, idade);
        System.out.printf("Curso: %s%n", curso);
        System.out.printf("Média: %.2f%n", media);

        teclado.close();
    }
}
