/**
 * Aula 13 — Strings e manipulação de texto.
 */
public class Textos {

    public static void main(String[] args) {
        String nome = "  Maria Clara Souza  ";

        // Limpeza e tamanho
        String limpo = nome.trim();
        System.out.println("Original: [" + nome + "]");
        System.out.println("trim():   [" + limpo + "]");
        System.out.println("Tamanho: " + limpo.length());

        // Maiúsculas e minúsculas
        System.out.println(limpo.toUpperCase());
        System.out.println(limpo.toLowerCase());

        // Caractere por posição (índice começa em 0)
        System.out.println("Inicial: " + limpo.charAt(0));
        System.out.println("Última letra: " + limpo.charAt(limpo.length() - 1));

        // Pedaços do texto
        System.out.println("Primeiro nome: " + limpo.substring(0, limpo.indexOf(' ')));
        String[] partes = limpo.split(" ");
        System.out.println("Sobrenome: " + partes[partes.length - 1]);

        // Busca e substituição
        System.out.println("Contém 'Clara'? " + limpo.contains("Clara"));
        System.out.println(limpo.replace("Souza", "Santos"));

        // Comparação: use equals, NUNCA == para comparar o conteúdo
        String a = "java";
        String b = new String("java");
        System.out.println("a == b ? " + (a == b));           // false: compara endereço
        System.out.println("a.equals(b) ? " + a.equals(b));   // true: compara conteúdo
        System.out.println("JAVA igual a java ignorando caixa? " + "JAVA".equalsIgnoreCase(a));

        // Percorrer letra a letra: contar vogais
        int vogais = 0;
        String texto = limpo.toLowerCase();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vogais++;
            }
        }
        System.out.println("Vogais em \"" + limpo + "\": " + vogais);

        // StringBuilder: montar texto grande sem criar várias Strings
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i);
            if (i < 5) sb.append(", ");
        }
        System.out.println("Montado: " + sb);
        System.out.println("Invertido: " + new StringBuilder("roma").reverse());
    }
}
