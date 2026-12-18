import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Aula 18 — Tratamento de erros com try/catch.
 * Exceção = erro que acontece com o programa RODANDO.
 * Sem tratamento, o programa para. Com try/catch, você decide o que fazer.
 */
public class LeituraSegura {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1) Divisão de inteiros por zero lança ArithmeticException
        try {
            int alunos = 0;
            int pontos = 100;
            System.out.println("Pontos por aluno: " + (pontos / alunos));
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // 2) Texto que não é número lança NumberFormatException
        String digitado = "dez";
        try {
            int nota = Integer.parseInt(digitado);
            System.out.println("Nota: " + nota);
        } catch (NumberFormatException e) {
            System.out.println("\"" + digitado + "\" não é um número.");
        }

        // 3) Índice fora do vetor
        int[] notas = {7, 8, 9};
        try {
            System.out.println(notas[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Esse índice não existe. O vetor vai de 0 a " + (notas.length - 1));
        } finally {
            System.out.println("O finally roda sempre, com ou sem erro.");
        }

        // 4) O padrão mais útil: ler um inteiro até o usuário acertar
        int idade = lerInteiro(teclado, "Idade: ");
        System.out.println("Idade registrada: " + idade);

        teclado.close();
    }

    static int lerInteiro(Scanner teclado, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return teclado.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números inteiros.");
                teclado.nextLine(); // descarta a entrada inválida
            }
        }
    }
}
