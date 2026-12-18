import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 10 — Momento de refatoração.
 * O SituacaoAluno.java da aula 6 atendia UM aluno. Aqui a mesma regra atende a turma inteira
 * com um laço, sem copiar e colar código. Para cada aluno, a saída é a mesma de antes.
 */
public class SituacaoTurma {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Quantos alunos na turma? ");
        int quantidade = teclado.nextInt();

        int aprovados = 0;
        for (int i = 1; i <= quantidade; i++) {
            System.out.println("\n--- Aluno " + i + " ---");
            System.out.print("Nota 1: ");
            double nota1 = teclado.nextDouble();
            System.out.print("Nota 2: ");
            double nota2 = teclado.nextDouble();
            System.out.print("Frequência (%): ");
            int frequencia = teclado.nextInt();

            double media = (nota1 + nota2) / 2;
            System.out.printf("Média: %.1f%n", media);

            // A mesma regra da aula 6, sem nenhuma mudança
            if (frequencia < 75) {
                System.out.println("Situação: Reprovado por falta");
            } else if (media >= 7) {
                System.out.println("Situação: Aprovado");
                aprovados++;
            } else if (media >= 5) {
                System.out.println("Situação: Recuperação");
            } else {
                System.out.println("Situação: Reprovado");
            }
        }

        System.out.println("\nAprovados: " + aprovados + " de " + quantidade);
        teclado.close();
    }
}
