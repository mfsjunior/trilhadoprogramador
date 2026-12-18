import java.util.Scanner;

/**
 * Aula 08 — Laço do-while.
 * O do-while executa o bloco PRIMEIRO e testa depois: roda pelo menos uma vez.
 * Por isso é perfeito para menus.
 */
public class MenuDoWhile {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== SISTEMA ACADÊMICO ===");
            System.out.println("1 - Ver horário");
            System.out.println("2 - Ver notas");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = teclado.nextInt();

            if (opcao == 1) {
                System.out.println("Segunda a sexta, das 19h às 22h.");
            } else if (opcao == 2) {
                System.out.println("Notas ainda não lançadas.");
            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        System.out.println("Até logo!");
        teclado.close();
    }
}
