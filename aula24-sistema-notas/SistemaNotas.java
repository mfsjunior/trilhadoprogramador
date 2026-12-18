import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Aula 24 — Projeto final da Trilha 1: Sistema de Notas de Alunos.
 *
 * Junta tudo o que vimos: variáveis, Scanner, condicionais, switch, laços,
 * vetores, matriz, Strings, métodos, try/catch, busca e ordenação.
 *
 * Estrutura de dados (vetores "paralelos": o índice i é o mesmo aluno em todos):
 *   nomes[i]      -> nome do aluno
 *   notas[i][p]   -> nota do aluno i na prova p
 *   lancadas[i]   -> quantas provas do aluno i já têm nota
 *
 * Na Trilha 2 vamos refazer este projeto com classes e objetos.
 */
public class SistemaNotas {

    static final int MAX_ALUNOS = 50;
    static final int QTD_PROVAS = 3;
    static final double MEDIA_APROVACAO = 7.0;
    static final double MEDIA_RECUPERACAO = 5.0;

    static String[] nomes = new String[MAX_ALUNOS];
    static double[][] notas = new double[MAX_ALUNOS][QTD_PROVAS];
    static int[] lancadas = new int[MAX_ALUNOS];
    static int totalAlunos = 0;

    static Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1 -> cadastrarAluno();
                case 2 -> lancarNotas();
                case 3 -> exibirRelatorio();
                case 4 -> buscarAluno();
                case 5 -> exibirRanking();
                case 6 -> exibirEstatisticas();
                case 0 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ===================== MENU =====================

    static void exibirMenu() {
        System.out.println();
        System.out.println("========= SISTEMA DE NOTAS =========");
        System.out.println(" 1 - Cadastrar aluno");
        System.out.println(" 2 - Lançar notas");
        System.out.println(" 3 - Relatório da turma");
        System.out.println(" 4 - Buscar aluno");
        System.out.println(" 5 - Ranking");
        System.out.println(" 6 - Estatísticas");
        System.out.println(" 0 - Sair");
        System.out.println("====================================");
    }

    // ===================== CADASTRO =====================

    static void cadastrarAluno() {
        if (totalAlunos == MAX_ALUNOS) {
            System.out.println("Turma cheia (" + MAX_ALUNOS + " alunos).");
            return;
        }
        String nome = lerTexto("Nome do aluno: ");
        if (buscarIndice(nome) != -1) {
            System.out.println("Já existe um aluno com esse nome.");
            return;
        }
        nomes[totalAlunos] = nome;
        lancadas[totalAlunos] = 0;
        totalAlunos++;
        System.out.println("Aluno cadastrado: " + nome + " (matrícula " + totalAlunos + ")");
    }

    // ===================== NOTAS =====================

    static void lancarNotas() {
        if (!temAlunos()) return;
        int i = buscarIndice(lerTexto("Nome do aluno: "));
        if (i == -1) {
            System.out.println("Aluno não encontrado.");
            return;
        }
        for (int p = 0; p < QTD_PROVAS; p++) {
            notas[i][p] = lerNota("Nota da prova " + (p + 1) + ": ");
        }
        lancadas[i] = QTD_PROVAS;
        System.out.printf("Notas lançadas. Média de %s: %.2f (%s)%n",
                nomes[i], media(i), situacao(i));
    }

    // ===================== RELATÓRIO =====================

    static void exibirRelatorio() {
        if (!temAlunos()) return;
        System.out.println();
        System.out.printf("%-3s %-20s %6s %6s %6s %7s  %s%n", "#", "Aluno", "P1", "P2", "P3", "Média", "Situação");
        System.out.println("-".repeat(70));
        for (int i = 0; i < totalAlunos; i++) {
            System.out.printf("%-3d %-20s", i + 1, nomes[i]);
            for (int p = 0; p < QTD_PROVAS; p++) {
                if (p < lancadas[i]) {
                    System.out.printf(" %6.1f", notas[i][p]);
                } else {
                    System.out.printf(" %6s", "-");
                }
            }
            if (lancadas[i] == QTD_PROVAS) {
                System.out.printf(" %7.2f  %s%n", media(i), situacao(i));
            } else {
                System.out.printf(" %7s  %s%n", "-", "Notas pendentes");
            }
        }
    }

    // ===================== BUSCA =====================

    static void buscarAluno() {
        if (!temAlunos()) return;
        String trecho = lerTexto("Nome ou parte do nome: ").toLowerCase();
        int encontrados = 0;
        for (int i = 0; i < totalAlunos; i++) {
            if (nomes[i].toLowerCase().contains(trecho)) {
                encontrados++;
                if (lancadas[i] == QTD_PROVAS) {
                    System.out.printf("- %s: média %.2f (%s)%n", nomes[i], media(i), situacao(i));
                } else {
                    System.out.println("- " + nomes[i] + ": notas pendentes");
                }
            }
        }
        if (encontrados == 0) System.out.println("Nenhum aluno encontrado.");
    }

    // Busca linear exata (sem diferenciar maiúsculas); -1 se não achar
    static int buscarIndice(String nome) {
        for (int i = 0; i < totalAlunos; i++) {
            if (nomes[i].equalsIgnoreCase(nome)) return i;
        }
        return -1;
    }

    // ===================== RANKING =====================

    static void exibirRanking() {
        // Monta um vetor com os índices dos alunos que já têm todas as notas
        int[] indices = new int[totalAlunos];
        int qtd = 0;
        for (int i = 0; i < totalAlunos; i++) {
            if (lancadas[i] == QTD_PROVAS) indices[qtd++] = i;
        }
        if (qtd == 0) {
            System.out.println("Nenhum aluno com notas completas.");
            return;
        }

        // Selection sort decrescente pela média (ordena os ÍNDICES, não mexe nos dados)
        for (int a = 0; a < qtd - 1; a++) {
            int maior = a;
            for (int b = a + 1; b < qtd; b++) {
                if (media(indices[b]) > media(indices[maior])) maior = b;
            }
            int aux = indices[a];
            indices[a] = indices[maior];
            indices[maior] = aux;
        }

        System.out.println("\n=== RANKING ===");
        for (int pos = 0; pos < qtd; pos++) {
            int i = indices[pos];
            System.out.printf("%2dº %-20s %.2f%n", pos + 1, nomes[i], media(i));
        }
    }

    // ===================== ESTATÍSTICAS =====================

    static void exibirEstatisticas() {
        int completos = 0, aprovados = 0, recuperacao = 0, reprovados = 0;
        double somaMedias = 0, maior = -1, menor = 11;

        for (int i = 0; i < totalAlunos; i++) {
            if (lancadas[i] < QTD_PROVAS) continue; // pula quem não tem todas as notas
            completos++;
            double m = media(i);
            somaMedias += m;
            if (m > maior) maior = m;
            if (m < menor) menor = m;
            switch (situacao(i)) {
                case "Aprovado" -> aprovados++;
                case "Recuperação" -> recuperacao++;
                default -> reprovados++;
            }
        }

        if (completos == 0) {
            System.out.println("Nenhum aluno com notas completas.");
            return;
        }
        System.out.println("\n=== ESTATÍSTICAS DA TURMA ===");
        System.out.printf("Alunos avaliados: %d de %d%n", completos, totalAlunos);
        System.out.printf("Média geral: %.2f%n", somaMedias / completos);
        System.out.printf("Maior média: %.2f | Menor média: %.2f%n", maior, menor);
        System.out.printf("Aprovados: %d (%.0f%%)%n", aprovados, 100.0 * aprovados / completos);
        System.out.printf("Recuperação: %d (%.0f%%)%n", recuperacao, 100.0 * recuperacao / completos);
        System.out.printf("Reprovados: %d (%.0f%%)%n", reprovados, 100.0 * reprovados / completos);
    }

    // ===================== REGRAS =====================

    static double media(int i) {
        double soma = 0;
        for (int p = 0; p < QTD_PROVAS; p++) soma += notas[i][p];
        return soma / QTD_PROVAS;
    }

    static String situacao(int i) {
        double m = media(i);
        if (m >= MEDIA_APROVACAO) return "Aprovado";
        if (m >= MEDIA_RECUPERACAO) return "Recuperação";
        return "Reprovado";
    }

    static boolean temAlunos() {
        if (totalAlunos == 0) {
            System.out.println("Nenhum aluno cadastrado ainda.");
            return false;
        }
        return true;
    }

    // ===================== LEITURA SEGURA =====================

    static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = teclado.nextInt();
                teclado.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Digite um número inteiro.");
                teclado.nextLine();
            }
        }
    }

    static double lerNota(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                double nota = teclado.nextDouble();
                teclado.nextLine();
                if (nota >= 0 && nota <= 10) return nota;
                System.out.println("A nota deve ficar entre 0 e 10.");
            } catch (InputMismatchException e) {
                System.out.println("Digite um número (ex.: 7.5).");
                teclado.nextLine();
            }
        }
    }

    static String lerTexto(String mensagem) {
        String texto;
        do {
            System.out.print(mensagem);
            texto = teclado.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }
}
