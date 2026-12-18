/**
 * Resolução do desafio da aula 20 — Ranking: notas em ordem DECRESCENTE e top 3.
 * Selection sort com a comparação invertida. Os nomes acompanham as notas nas trocas.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bruno", "Carla", "Diego", "Elisa"};
        double[] notas = {8.2, 6.5, 9.7, 7.0, 9.1};

        for (int i = 0; i < notas.length - 1; i++) {
            int maior = i;
            for (int j = i + 1; j < notas.length; j++) {
                if (notas[j] > notas[maior]) maior = j;
            }
            double auxNota = notas[i];
            notas[i] = notas[maior];
            notas[maior] = auxNota;

            String auxNome = nomes[i];
            nomes[i] = nomes[maior];
            nomes[maior] = auxNome;
        }

        System.out.println("=== TOP 3 ===");
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + "º " + nomes[i] + " - " + notas[i]);
        }
    }
}
