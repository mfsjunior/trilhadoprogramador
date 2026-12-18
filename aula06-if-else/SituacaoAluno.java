import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 06 — Condicionais: if, else e else if.
 * Regra do sistema acadêmico:
 *   - frequência abaixo de 75%       -> Reprovado por falta
 *   - média >= 7                     -> Aprovado
 *   - média >= 5 (e menor que 7)     -> Recuperação
 *   - média < 5                      -> Reprovado
 */
public class SituacaoAluno {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Nota 1: ");
        double nota1 = teclado.nextDouble();
        System.out.print("Nota 2: ");
        double nota2 = teclado.nextDouble();
        System.out.print("Frequência (%): ");
        int frequencia = teclado.nextInt();

        double media = (nota1 + nota2) / 2;
        System.out.printf("Média: %.1f%n", media);

        // if simples
        if (media == 10) {
            System.out.println("Nota máxima! Parabéns!");
        }

        // if / else if / else: só UM bloco é executado, de cima para baixo
        if (frequencia < 75) {
            System.out.println("Situação: Reprovado por falta");
        } else if (media >= 7) {
            System.out.println("Situação: Aprovado");
        } else if (media >= 5) {
            System.out.println("Situação: Recuperação");
        } else {
            System.out.println("Situação: Reprovado");
        }

        // Condição composta com && (E)
        if (media >= 9 && frequencia >= 90) {
            System.out.println("Aluno destaque da turma!");
        }

        teclado.close();
    }
}
