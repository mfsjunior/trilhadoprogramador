import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 08 — Laço while.
 * O while testa a condição ANTES de cada volta: pode rodar zero vezes.
 */
public class ValidaNota {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        // 1) Contador: o clássico "repita N vezes"
        int contador = 1;
        while (contador <= 5) {
            System.out.println("Volta número " + contador);
            contador++; // sem esta linha o laço nunca termina (laço infinito)
        }

        // 2) Validação: repete ENQUANTO a entrada for inválida
        System.out.print("\nDigite uma nota (0 a 10): ");
        double nota = teclado.nextDouble();

        while (nota < 0 || nota > 10) {
            System.out.print("Nota inválida! Digite de 0 a 10: ");
            nota = teclado.nextDouble();
        }
        System.out.println("Nota registrada com sucesso: " + nota);

        // 3) Acumulador: soma valores enquanto o usuário não digitar -1
        double soma = 0;
        int quantidade = 0;
        System.out.print("\nDigite as notas da turma (-1 para parar): ");
        double valor = teclado.nextDouble();
        while (valor != -1) {
            soma += valor;
            quantidade++;
            valor = teclado.nextDouble();
        }
        if (quantidade > 0) {
            System.out.printf("Média da turma: %.2f (%d notas)%n", soma / quantidade, quantidade);
        } else {
            System.out.println("Nenhuma nota digitada.");
        }

        teclado.close();
    }
}
