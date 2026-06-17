package trabalho_compilador.lexico;

import java.util.ArrayList;
import java.util.List;

public class Scanner {
    private final String codigoFonte;
    private final List<Token> tokens = new ArrayList<>();
    private int inicio = 0;   // onde a palavra atual começou
    private int atual = 0;    // ponteiro andando pra frente
    private int linha = 1;

    public Scanner(String codigoFonte) {
        this.codigoFonte = codigoFonte;
    }

    public List<Token> scan() {
        while (atual < codigoFonte.length()) {
            inicio = atual; // O token começa onde o 'atual' está
            char c = avancar(); // Lê o caractere e já joga o 'atual' para frente

            // Essa classe é muito complexa mas pra resumir
            // recebemos o codigo fonte em String e analisamos caractere por caractere usando dois ponteiros
            // inicio e atual e um grande laço para filtrar, se for simbolos simples ja eh gerado tokens como o ==
            // e o metodo espiar sendo crucial para olhar a frente antes de decidir

            switch (c) {
                case ';': tokens.add(new Token(TipoTokens.PONTO_VIRGULA, ";", linha)); break;
                case '+': tokens.add(new Token(TipoTokens.SOMA, "+", linha)); break;
                case '/': tokens.add(new Token(TipoTokens.DIVISAO, "/", linha)); break;
                case '-': tokens.add(new Token(TipoTokens.MENOS, "-", linha)); break;
                case '*': tokens.add(new Token(TipoTokens.PRODUTO, "*", linha)); break;
                case '(': tokens.add(new Token(TipoTokens.ABRE_P, "(", linha)); break;
                case ')': tokens.add(new Token(TipoTokens.FECHA_P, ")", linha)); break;
                case ',': tokens.add(new Token(TipoTokens.VIRGULA, ",", linha)); break;
                case '{': tokens.add(new Token(TipoTokens.ABRE_CHAVE, "{", linha)); break; // ✨ Ajustado
                case '}': tokens.add(new Token(TipoTokens.FECHA_CHAVE, "}", linha)); break;

                // OPERADORES LÓGICOS E ATRIBUIAÇÃO
                case '>':
                    tokens.add(new Token(TipoTokens.MAIORQUE, ">", linha));
                    break;
                case '<':
                    tokens.add(new Token(TipoTokens.MENORQUE, "<", linha));
                    break;
                case '=':
                    // Se o próximo caractere também for '=', é o operador lógico de IGUAL (==)
                    if (espiar() == '=') {
                        avancar(); // consome o segundo '='
                        tokens.add(new Token(TipoTokens.IGUAL, "==", linha));
                    } else {
                        tokens.add(new Token(TipoTokens.ATRIBUICAO, "=", linha)); // x = 10
                    }
                    break;

                case '!':
                    // se for '!=', pode ser o diferente
                    if (espiar() == '=') {
                        avancar(); // consome o '='
                        tokens.add(new Token(TipoTokens.DIFERENTE, "!=", linha)); // x != 10
                    } else {
                        System.out.println("Erro Lexico: Caractere '!' isolado invalido na linha " + linha);
                    }
                    break;

                // ignorar espaços vazios
                case ' ':
                case '\t': //tab
                case '\r':  //quebra linha
                    break;

                // Quebra de linha
                case '\n':
                    linha++;
                    break;

                // strings entre aspas
                case '"':
                    lerString();
                    break;

                default:
                    if (isDigito(c)) {
                        lerNumero();
                    } else if (isLetterOrUnderscore(c)) {
                        lerPalavraOuComando();
                    } else {
                        System.out.println("Erro Lexico: Caractere desconhecido '" + c + "' na linha " + linha);
                    }
                    break;
            }
        }

        tokens.add(new Token(TipoTokens.FIM, "", linha));
        return tokens;
    }

    // lemos a letra onde o ponteiro atual esta e joga o ponteiro pra proxima letra
    private char avancar() {
        return codigoFonte.charAt(atual++);
    }

    // a gente precisou dele para o caso do ' == ' ele literalmente ve quem eh o proximo mas nao move o que esta
    private char espiar() {
        if (atual >= codigoFonte.length()) return '\0';
        return codigoFonte.charAt(atual);
    }

    private void lerString() {
        while (espiar() != '"' && atual < codigoFonte.length()) {
            if (espiar() == '\n') linha++;
            avancar();
        }

        if (atual >= codigoFonte.length()) {
            System.out.println("Erro Lexico: String nao fechada na linha " + linha);
            return;
        }

        avancar(); // Pula a aspas de fechamento

        String texto = codigoFonte.substring(inicio + 1, atual - 1);
        tokens.add(new Token(TipoTokens.TEXTO, texto, linha));
    }

    private void lerNumero() {
        // Enquanto o próximo caractere for número, avança
        while (isDigito(espiar())) {
            avancar();
        }
        String numero = codigoFonte.substring(inicio, atual); // se tipo for numero com 2 algarismos, 20
        tokens.add(new Token(TipoTokens.NUMERO, numero, linha));
    }

    private void lerPalavraOuComando() {
        while (isLetterOrUnderscore(espiar()) || isDigito(espiar())) {
            avancar();
        }

        String palavra = codigoFonte.substring(inicio, atual);
        TipoTokens tipo;

        // MAPEAR OS REQUISITOS DA PROFESSORA AQUI DENTRO:
        switch (palavra.toLowerCase()) {
            case "int":     tipo = TipoTokens.INT; break;
            case "string":  tipo = TipoTokens.STRING; break;
            case "boolean": tipo = TipoTokens.BOOLEAN; break;
            case "print":   tipo = TipoTokens.PRINT; break;
            case "read":    tipo = TipoTokens.READ; break;
            case "if":      tipo = TipoTokens.IF; break;
            case "else":    tipo = TipoTokens.ELSE; break;
            case "while":   tipo = TipoTokens.WHILE; break;
            case "true":    tipo = TipoTokens.TRUE; break;
            case "false":   tipo = TipoTokens.FALSE; break;
            default:        tipo = TipoTokens.VARIAVEL; break; // Se não for palavra-chave, é uma variável do usuário
        }

        tokens.add(new Token(tipo, palavra, linha));
    }

    private boolean isDigito(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean isLetterOrUnderscore(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_';
    }
}