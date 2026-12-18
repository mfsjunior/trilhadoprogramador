import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 11 — Vetores (arrays).
 * Um vetor guarda VÁRIOS valores do mesmo tipo, acessados por índice (começa em 0).
 */
public class NotasTurma {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        final int TAMANHO = 5;
        double[] notas = new double[TAMANHO];

        // Preencher
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota do aluno " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
        }

        // Somar, achar maior e menor em uma única passada
        double soma = 0;
        double maior = notas[0];
        double menor = notas[0];
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
            if (notas[i] > maior) maior = notas[i];
            if (notas[i] < menor) menor = notas[i];
        }
        double media = soma / notas.length;

        System.out.printf("%nMédia da turma: %.2f%n", media);
        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);

        // Quem ficou acima da média? (só dá para saber porque guardamos as notas)
        System.out.print("Acima da média: ");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > media) {
                System.out.print("aluno " + (i + 1) + " (" + notas[i] + ")  ");
            }
        }
        System.out.println();

        // Percorrer de trás para frente
        System.out.print("Notas na ordem inversa: ");
        for (int i = notas.length - 1; i >= 0; i--) {
            System.out.print(notas[i] + " ");
        }
        System.out.println();

        // Vetor já inicializado
        String[] nomes = {"Ana", "Bruno", "Carla"};
        System.out.println("Primeiro: " + nomes[0] + ", último: " + nomes[nomes.length - 1]);
        // nomes[3] daria ArrayIndexOutOfBoundsException: o último índice é length - 1

        teclado.close();
    }
}
