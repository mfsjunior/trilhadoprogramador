import java.util.Scanner;

/**
 * Resolução do desafio da aula 08 — Login com no máximo 3 tentativas.
 * Duas condições de parada: acertou a senha OU acabaram as tentativas.
 * (A senha fixa no código é só para fins didáticos: na trilha 4 vamos ver
 * por que senha nunca fica no código nem em texto puro.)
 */
public class DesafioResolucao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        final String SENHA_CORRETA = "1234";
        final int MAX_TENTATIVAS = 3;

        int tentativas = 0;
        boolean acessoLiberado = false;

        while (tentativas < MAX_TENTATIVAS && !acessoLiberado) {
            System.out.print("Senha: ");
            String senha = teclado.next();
            tentativas++;

            if (senha.equals(SENHA_CORRETA)) {
                acessoLiberado = true;
            } else {
                System.out.println("Senha incorreta. Restam " + (MAX_TENTATIVAS - tentativas) + " tentativa(s).");
            }
        }

        if (acessoLiberado) {
            System.out.println("Acesso liberado!");
        } else {
            System.out.println("Conta bloqueada.");
        }
        teclado.close();
    }
}
