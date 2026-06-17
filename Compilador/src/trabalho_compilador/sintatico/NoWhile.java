package trabalho_compilador.sintatico;

import java.util.List;

public class NoWhile extends Comando {
    private final String condicao;
    private final List<Comando> blocoWhile;

    public NoWhile(String condicao, List<Comando> blocoWhile) {
        this.condicao = condicao;
        this.blocoWhile = blocoWhile;
    }

    @Override
    public String toString() {
        return "NoWhile [Condição: (" + condicao + "), Bloco: " + blocoWhile + "]";
    }
}