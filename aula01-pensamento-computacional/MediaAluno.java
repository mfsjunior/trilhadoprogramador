/**
 * Aula 01 — Do fluxograma para o Java.
 * Algoritmo sequencial: entrada -> processamento -> saída.
 * (Nesta aula as notas ainda são fixas; na aula 04 vamos ler do teclado.)
 */
public class MediaAluno {

    public static void main(String[] args) {
        // ENTRADA
        double nota1 = 8.0;
        double nota2 = 7.0;

        // PROCESSAMENTO
        double media = (nota1 + nota2) / 2;

        // SAÍDA
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + media);
    }
}
