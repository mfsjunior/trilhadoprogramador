/**
 * Aula 03 — Variáveis e tipos de dados.
 * Uma variável é uma "caixa" com nome, tipo e valor.
 */
public class Variaveis {

    public static void main(String[] args) {
        // Tipos primitivos mais usados
        int idade = 20;              // números inteiros
        double nota = 8.5;           // números com casas decimais
        boolean matriculado = true;  // verdadeiro ou falso
        char turma = 'A';            // um único caractere (aspas simples)

        // String não é primitivo, mas é usado o tempo todo (aspas duplas)
        String nome = "Maria Silva";

        // Constante: o valor não pode mudar depois
        final double MEDIA_APROVACAO = 7.0;

        System.out.println("=== DADOS DO ALUNO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Nota: " + nota);
        System.out.println("Matriculado: " + matriculado);
        System.out.println("Turma: " + turma);
        System.out.println("Média para aprovação: " + MEDIA_APROVACAO);

        // Uma variável pode receber novo valor
        idade = idade + 1;
        System.out.println("Idade no ano que vem: " + idade);

        // Cuidado 1: divisão entre inteiros descarta a parte decimal
        int a = 7;
        int b = 2;
        System.out.println("7 / 2 com int = " + (a / b));            // 3
        System.out.println("7 / 2 com double = " + ((double) a / b)); // 3.5

        // Cuidado 2: conversão (casting) de double para int corta as decimais
        double notaFinal = 9.9;
        int notaInteira = (int) notaFinal;
        System.out.println("(int) 9.9 = " + notaInteira); // 9

        // Concatenação: + com String junta textos
        System.out.println("Resultado: " + 1 + 2);   // Resultado: 12
        System.out.println("Resultado: " + (1 + 2)); // Resultado: 3
    }
}
