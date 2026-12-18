/**
 * Aula 14 — Métodos e parâmetros.
 * Um método é um bloco com nome que você chama quando precisa.
 * Anatomia: static <tipoDeRetorno> nome(<parâmetros>) { ... }
 */
public class Metodos {

    public static void main(String[] args) {
        exibirTitulo("BOLETIM DO ALUNO");

        double media = calcularMedia(8.0, 6.5);
        System.out.println("Média: " + media);
        System.out.println("Situação: " + situacao(media));

        System.out.println("Maior entre 7 e 12: " + maior(7, 12));
        System.out.println("10 é par? " + ehPar(10));
        System.out.printf("Área do círculo de raio 2: %.2f%n", areaCirculo(2));

        System.out.println("Média aritmética: " + mediaPorTipo(8, 6, 10, 'A'));
        System.out.println("Média ponderada (5,3,2): " + mediaPorTipo(8, 6, 10, 'P'));
    }

    // void: não devolve nada, só executa
    static void exibirTitulo(String texto) {
        System.out.println("*****************************");
        System.out.println("  " + texto);
        System.out.println("*****************************");
    }

    // double: devolve um valor com return
    static double calcularMedia(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    // Um método pode usar outro método
    static String situacao(double media) {
        if (media >= 7) return "Aprovado";
        if (media >= 5) return "Recuperação";
        return "Reprovado";
    }

    static int maior(int a, int b) {
        return (a > b) ? a : b; // operador ternário: condição ? seVerdade : seFalso
    }

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    static double areaCirculo(double raio) {
        return Math.PI * raio * raio;
    }

    // 'A' = aritmética | 'P' = ponderada com pesos 5, 3 e 2
    static double mediaPorTipo(double n1, double n2, double n3, char tipo) {
        if (tipo == 'P') {
            return (n1 * 5 + n2 * 3 + n3 * 2) / 10;
        }
        return (n1 + n2 + n3) / 3;
    }
}
