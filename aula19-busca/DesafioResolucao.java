import java.util.Scanner;

/**
 * Resolução do desafio da aula 19 — Buscar aluno pelo nome.
 * Busca linear em vetor de Strings, sem diferenciar maiúsculas.
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        String[] alunos = {"Ana", "Bruno", "Carla", "Diego", "Elisa"};
        Scanner teclado = new Scanner(System.in);

        System.out.print("Nome do aluno: ");
        String nome = teclado.nextLine().trim();

        int posicao = buscarPorNome(alunos, nome);
        if (posicao == -1) {
            System.out.println("Aluno não encontrado.");
        } else {
            System.out.println(alunos[posicao] + " está na posição " + posicao + ".");
        }
        teclado.close();
    }

    static int buscarPorNome(String[] nomes, String alvo) {
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(alvo)) return i;
        }
        return -1;
    }
}
