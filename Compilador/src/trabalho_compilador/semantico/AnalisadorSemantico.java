package trabalho_compilador.semantico;

import trabalho_compilador.sintatico.Comando;
import trabalho_compilador.sintatico.NoDeclaracao;
import trabalho_compilador.sintatico.NoAtribuicao;
import java.util.List;

public class AnalisadorSemantico {
    private final TabelaSimbolos tabela = new TabelaSimbolos();

    public void analisar(List<Comando> comandos) {
        for (Comando cmd : comandos) {
            // 1. Valida as Declarações (ex: int x;)
            if (cmd instanceof NoDeclaracao) {
                NoDeclaracao dec = (NoDeclaracao) cmd;
                if (tabela.existe(dec.getNomeVariavel())) { // para nao criar variavel repetida
                    System.err.println("Erro Semântico: Variável '" + dec.getNomeVariavel() + "' já foi declarada.");
                } else {
                    tabela.adicionar(dec.getNomeVariavel(), dec.getTipo()); // variavel de nome nunca usado
                }
            }
            // aqui é pra evitar adicionar valor em uma variavel nunca declarada
            else if (cmd instanceof NoAtribuicao) {
                NoAtribuicao atr = (NoAtribuicao) cmd;

                if (!tabela.existe(atr.getNomeVariavel())) {
                    System.err.println("Erro Semântico: Variável '" + atr.getNomeVariavel() + "' não foi declarada antes de ser usada.");
                } else {
                    // ✨ Validação Semântica de Tipo (Type Checking)
                    String tipoDeclarado = tabela.getTipo(atr.getNomeVariavel()); // Pega se é int ou string

                    // Convertemos o valor digitado para minúsculo antes de comparar
                    String valor = atr.getValor().toLowerCase();

                    if (tipoDeclarado.equals("int")) {
                        // Se for int, o valor não pode ser "true", "false" e nem ter aspas de string
                        if (valor.equals("true") || valor.equals("false")) {
                            System.err.println("Erro Semântico: Não se pode atribuir um booleano à variável inteira '" + atr.getNomeVariavel() + "'.");
                        }
                    }
                }
            }
        }
    }
}