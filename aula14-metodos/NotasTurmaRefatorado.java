import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 14 — Momento de refatoração.
 * O NotasTurma.java da aula 11 fazia tudo dentro do main. Aqui cada tarefa virou um método.
 * Teste de regressão: rode os dois com as mesmas notas. Média, maior e menor têm que ser iguais.
 */
public class NotasTurmaRefatorado {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        double[] notas = lerNotas(teclado, 5);
        double media = media(notas);

        System.out.printf("%nMédia da turma: %.2f%n", media);
        System.out.println("Maior nota: " + maior(notas));
        System.out.println("Menor nota: " + menor(notas));
        mostrarAcimaDe(notas, media);

        teclado.close();
    }

    static double[] lerNotas(Scanner teclado, int quantidade) {
        double[] notas = new double[quantidade];
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota do aluno " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
        }
        return notas;
    }

    static double media(double[] notas) {
        double soma = 0;
        for (double n : notas) soma += n;
        return soma / notas.length;
    }

    static double maior(double[] notas) {
        double maior = notas[0];
        for (double n : notas) if (n > maior) maior = n;
        return maior;
    }

    static double menor(double[] notas) {
        double menor = notas[0];
        for (double n : notas) if (n < menor) menor = n;
        return menor;
    }

    static void mostrarAcimaDe(double[] notas, double limite) {
        System.out.print("Acima da média: ");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > limite) {
                System.out.print("aluno " + (i + 1) + " (" + notas[i] + ")  ");
            }
        }
        System.out.println();
    }
}
