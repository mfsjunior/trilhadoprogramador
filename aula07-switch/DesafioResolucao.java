import java.util.Scanner;

/**
 * Resolução do desafio da aula 07 — Dia da semana (1 = Domingo ... 7 = Sábado).
 * Usa o switch moderno com seta e agrupa os casos de fim de semana.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Número do dia (1 a 7): ");
        int dia = teclado.nextInt();

        String nome = switch (dia) {
            case 1 -> "Domingo";
            case 2 -> "Segunda-feira";
            case 3 -> "Terça-feira";
            case 4 -> "Quarta-feira";
            case 5 -> "Quinta-feira";
            case 6 -> "Sexta-feira";
            case 7 -> "Sábado";
            default -> "Dia inválido";
        };
        System.out.println(nome);

        switch (dia) {
            case 1, 7 -> System.out.println("Fim de semana: sem aula!");
            case 2, 3, 4, 5, 6 -> System.out.println("Dia de aula.");
            default -> { }
        }

        teclado.close();
    }
}
