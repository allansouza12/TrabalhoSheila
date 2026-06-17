package trabalho_compilador.sintatico;

import java.util.List;

public class NoIf extends Comando {
    private final String condicao;
    private final List<Comando> blocoIf;
    private final List<Comando> blocoElse; // pode ser null se não houver else

    public NoIf(String condicao, List<Comando> blocoIf, List<Comando> blocoElse) {
        this.condicao = condicao;
        this.blocoIf = blocoIf;
        this.blocoElse = blocoElse;
    }

    @Override
    public String toString() {
        return "NoIf [Condição: (" + condicao + "), Bloco If: " + blocoIf + ", Bloco Else: " + blocoElse + "]";
    }
}