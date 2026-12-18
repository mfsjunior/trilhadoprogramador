/**
 * Aula 15 — Escopo e retorno.
 * Escopo = onde uma variável "existe". Ela vive dentro das chaves { } onde nasceu.
 */
public class Escopo {

    // Variável da classe (static): visível em todos os métodos desta classe
    static int totalDeAlunos = 0;

    public static void main(String[] args) {
        cadastrar("Ana");
        cadastrar("Bruno");
        System.out.println("Total de alunos: " + totalDeAlunos);

        // Escopo de bloco
        for (int i = 0; i < 3; i++) {
            int dobro = i * 2; // 'i' e 'dobro' só existem dentro do for
            System.out.println("i = " + i + ", dobro = " + dobro);
        }
        // System.out.println(i); // ERRO de compilação: i não existe aqui

        // Passagem por VALOR: o método recebe uma CÓPIA do número
        int nota = 5;
        tentarAumentar(nota);
        System.out.println("Nota depois de tentarAumentar: " + nota); // continua 5

        // Com vetor, o método recebe uma cópia do ENDEREÇO: mexe no original
        int[] notas = {5, 6, 7};
        aumentarTodas(notas);
        System.out.println("Notas depois de aumentarTodas: " + notas[0] + ", " + notas[1] + ", " + notas[2]);

        // O jeito certo de "mudar" um número: devolver com return
        nota = aumentar(nota);
        System.out.println("Nota com return: " + nota);

        // return também encerra o método antes do fim (retorno antecipado)
        System.out.println(classificar(-3));
        System.out.println(classificar(8));
    }

    static void cadastrar(String nome) {
        totalDeAlunos++;
        String mensagem = "Cadastrado: " + nome; // variável local
        System.out.println(mensagem);
    }

    static void tentarAumentar(int valor) {
        valor = valor + 1; // muda só a cópia
    }

    static void aumentarTodas(int[] valores) {
        for (int i = 0; i < valores.length; i++) {
            valores[i]++;
        }
    }

    static int aumentar(int valor) {
        return valor + 1;
    }

    static String classificar(double nota) {
        if (nota < 0 || nota > 10) {
            return "Nota inválida"; // sai do método aqui
        }
        return nota >= 7 ? "Aprovado" : "Não aprovado";
    }
}
