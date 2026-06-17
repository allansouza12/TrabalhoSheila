package trabalho_compilador.sintatico;

import trabalho_compilador.lexico.Token;
import trabalho_compilador.lexico.TipoTokens;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    private final List<Token> tokens; // tokens eh geral que veio bonitin la de lexico e sintatico
    private int atual = 0; // ponteiro atual

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public List<Comando> parse() {
        List<Comando> comandos = new ArrayList<>();
        while (!isFim()) {
            Comando cmd = comando(); // aqui ele faz assim : se começar com int vou processar como uma
            //declaracao e se começar com variavel é uma atribuição
            if (cmd != null) {
                comandos.add(cmd); // checagem de segurança
            }
        }
        return comandos; // apos while, compilador chegou ao fim do arquivo, nós organizados agora
    }

    private Comando comando() { // aqui é pra ver se foi print, variavel ou int
        if (verificar(TipoTokens.INT) || verificar(TipoTokens.STRING) || verificar(TipoTokens.BOOLEAN)) {
            return declaracao();
        }

        if (verificar(TipoTokens.PRINT)) {
            return comandoPrint();
        }

        // Reconhecer atribuição (ex: x = 20;)
        if (verificar(TipoTokens.VARIAVEL)) {
            return atribuicao();
        }
        if (verificar(TipoTokens.IF)) {
            return comandoIf();
        }
        if (verificar(TipoTokens.WHILE)) {
            return comandoWhile();
        }

        System.err.println("Erro Sintatico: Comando invalido na linha " + espiar().linha + " (Token: " + espiar().lexema + ")");
        avancar();
        return null;
    }

    private Comando atribuicao() {
        Token varToken = avancar();
        String nomeVariavel = varToken.lexema; // Consome o nome da variável

        if (!verificar(TipoTokens.ATRIBUICAO)) { // se o token atual NAO for um sinal de atribuicao...
            System.err.println("Erro Sintatico: Esperava '=' após a variável na linha " + espiar().linha);
            return null;
        }
        avancar(); // Consome o '='

        // Lógica para tratar números negativos
        boolean ehNegativo = false; // flag

        if (verificar(TipoTokens.MENOS)) {
            ehNegativo = true;
            avancar(); // Consome o '-'
        }

        String valor = expressaoLogica();

        if (ehNegativo) {
            valor = "-" + valor; // hard coded
        }

        if (!verificar(TipoTokens.PONTO_VIRGULA)) {
            System.err.println("Erro Sintatico: Esqueceu o ';' no final na linha " + espiar().linha);
            return null;
        }
        avancar(); // Consome o ';' único correto

        return new NoAtribuicao(nomeVariavel, valor);
    }

    private Comando declaracao() {
        Token tipoToken = avancar();
        String tipo = tipoToken.lexema;

        if (!verificar(TipoTokens.VARIAVEL)) {
            System.err.println("Erro Sintatico: Esperava o nome da variavel na linha " + espiar().linha);
            return null;
        }
        Token varToken = avancar();
        String nomeVariavel = varToken.lexema;

        if (!verificar(TipoTokens.PONTO_VIRGULA)) {
            System.err.println("Erro Sintatico: Esqueceu o ';' na linha " + espiar().linha);
            return null;
        }
        avancar();

        return new NoDeclaracao(tipo, nomeVariavel);
    }

    private Comando comandoPrint() {
        avancar(); // pula print

        if (!verificar(TipoTokens.VARIAVEL)) {
            System.err.println("Erro Sintatico: Esperava variavel apos o print na linha " + espiar().linha);
            return null;
        }
        Token varToken = avancar();
        String nomeVariavel = varToken.lexema;

        if (!verificar(TipoTokens.PONTO_VIRGULA)) {
            System.err.println("Erro Sintatico: Esqueceu o ';' na linha " + espiar().linha);
            return null;
        }
        avancar();

        return new NoPrint(nomeVariavel);
    }

    // Processa a estrutura do IF-ELSE
    private Comando comandoIf() {
        avancar(); // Consome 'if'

        if (!verificar(TipoTokens.ABRE_P)) {
            System.err.println("Erro Sintatico: Esperava '(' após o if na linha " + espiar().linha);
            return null;
        }
        avancar(); // Consome '('

        String condicao = expressaoLogica(); // Lê a comparação (ex: x > 10)

        if (!verificar(TipoTokens.FECHA_P)) {
            System.err.println("Erro Sintatico: Esperava ')' após a condição na linha " + espiar().linha);
            return null;
        }
        avancar(); // Consome ')'

        List<Comando> blocoIf = bloco(); // Lê o bloco do IF entre chaves

        List<Comando> blocoElse = null;
        // Se o próximo token for um ELSE, processa o bloco dele também
        if (verificar(TipoTokens.ELSE)) {
            avancar(); // Consome 'else'
            blocoElse = bloco(); // Lê o bloco do ELSE entre chaves
        }

        return new NoIf(condicao, blocoIf, blocoElse);
    }

    // Processa a estrutura do WHILE
    private Comando comandoWhile() {
        avancar(); // Consome 'while'

        if (!verificar(TipoTokens.ABRE_P)) {
            System.err.println("Erro Sintatico: Esperava '(' após o while na linha " + espiar().linha);
            return null;
        }
        avancar(); // Consome '('

        String condicao = expressaoLogica(); // Lê a condição de repetição

        if (!verificar(TipoTokens.FECHA_P)) {
            System.err.println("Erro Sintatico: Esperava ')' após a condição na linha " + espiar().linha);
            return null;
        }
        avancar(); // Consome ')'

        List<Comando> blocoWhile = bloco(); // Lê o bloco do WHILE entre chaves

        return new NoWhile(condicao, blocoWhile);
    }

    // Método auxiliar para ler vários comandos entre chaves { ... }
    private List<Comando> bloco() {
        List<Comando> comandosDoBloco = new ArrayList<>();

        if (!verificar(TipoTokens.ABRE_CHAVE)) {
            System.err.println("Erro Sintatico: Esperava '{' para iniciar o bloco na linha " + espiar().linha);
            return comandosDoBloco;
        }
        avancar(); // Consome '{'

        // Enquanto não achar o fecha chaves '}' e não for o fim do arquivo, lê comandos internos
        while (!verificar(TipoTokens.FECHA_CHAVE) && !isFim()) {
            Comando cmd = comando();
            if (cmd != null) {
                comandosDoBloco.add(cmd);
            }
        }

        if (!verificar(TipoTokens.FECHA_CHAVE)) {
            System.err.println("Erro Sintatico: Esperava '}' para fechar o bloco na linha " + espiar().linha);
            return comandosDoBloco;
        }
        avancar(); // Consome '}'

        return comandosDoBloco;
    }

    // Novo método para processar operações lógicas (==, !=, <, >)
    private String expressaoLogica() {
        // Primeiro ele lê o lado esquerdo (pode ser um número, conta ou variável)
        String esquerda = expressao();

        // Se o próximo token for um operador lógico...
        if (verificar(TipoTokens.IGUAL) || verificar(TipoTokens.DIFERENTE) ||
                verificar(TipoTokens.MENORQUE) || verificar(TipoTokens.MAIORQUE)) {

            Token operador = avancar(); // Consome o operador (ex: ==)
            String direita = expressao(); // Lê o lado direito

            // Retorna a expressão lógica montada como texto para facilitar o uso
            return esquerda + " " + operador.lexema + " " + direita;
        }

        // Se não tiver operador lógico, devolve só o que leu no lado esquerdo mesmo
        return esquerda;
    }

    // 1. Cuida de Somas (+) e Subtrações (-)
    private String expressao() {
        String resultado = termo();

        while (verificar(TipoTokens.SOMA) || verificar(TipoTokens.MENOS)) {
            Token operador = avancar();
            String proximoTermo = termo();

            try {
                int val1 = Integer.parseInt(resultado);
                int val2 = Integer.parseInt(proximoTermo);
                if (operador.tipo == TipoTokens.SOMA) {
                    resultado = String.valueOf(val1 + val2);
                } else {
                    resultado = String.valueOf(val1 - val2);
                }
            } catch (NumberFormatException e) {
                resultado = resultado + " " + operador.lexema + " " + proximoTermo;
            }
        }
        return resultado;
    }

    // 2. Cuida de Multiplicações (*) e Divisões (/)
    private String termo() {
        String resultado = factor(); // Chamada interna para a base da expressão

        // ✨ CORRIGIDO: Agora usando PRODUTO para casar com o seu Scanner!
        while (verificar(TipoTokens.PRODUTO) || verificar(TipoTokens.DIVISAO)) {
            Token operador = avancar();
            String proximoFator = factor(); // Busca o próximo operando isolado

            try {
                int val1 = Integer.parseInt(resultado);
                int val2 = Integer.parseInt(proximoFator);
                if (operador.tipo == TipoTokens.PRODUTO) {
                    resultado = String.valueOf(val1 * val2);
                } else {
                    resultado = String.valueOf(val1 / val2);
                }
            } catch (NumberFormatException e) {
                resultado = resultado + " " + operador.lexema + " " + proximoFator;
            }
        }
        return resultado;
    }

    // 3. Cuida da base: ou é um Número isolado, ou é uma Variável
    private String factor() { // Alterado o nome interno para não conflitar com a palavra fator se necessário
        if (verificar(TipoTokens.NUMERO) || verificar(TipoTokens.VARIAVEL) || verificar(TipoTokens.TEXTO) || verificar(TipoTokens.TRUE) || verificar(TipoTokens.FALSE)) {
            return avancar().lexema;
        }

        System.err.println("Erro Sintatico: Esperava um número, variável ou valor na linha " + espiar().linha + " (Token atual: " + espiar().lexema + ")");
        avancar();
        return "0";
    }

    private Token espiar() {
        return tokens.get(atual);
    }

    private Token avancar() {
        if (!isFim()) atual++;
        return tokens.get(atual - 1);
    }

    private boolean verificar(TipoTokens tipo) {
        if (isFim()) return false;
        return espiar().tipo == tipo; // retorna true se forem iguais, "sim o token atual é oque vc queria"
    }

    private boolean isFim() {
        return espiar().tipo == TipoTokens.FIM; // la da linha 18 do while, agora acabou
    }
}