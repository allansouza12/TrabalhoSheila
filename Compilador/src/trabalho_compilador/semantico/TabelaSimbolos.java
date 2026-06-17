package trabalho_compilador.semantico;

import java.util.HashMap;
import java.util.Map;

public class TabelaSimbolos {
    private final Map<String, String> tabela = new HashMap<>();

    // Adiciona uma variável na tabela
    public void adicionar(String nome, String tipo) {
        tabela.put(nome, tipo);
    }

    // Verifica se a variável já existe
    public boolean existe(String nome) {
        return tabela.containsKey(nome);
    }

    // Retorna o tipo da variável (int ou string)
    public String getTipo(String nome) {
        return tabela.get(nome);
    }
}