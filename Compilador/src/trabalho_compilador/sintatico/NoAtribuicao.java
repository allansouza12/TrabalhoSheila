package trabalho_compilador.sintatico;

public class NoAtribuicao extends Comando {
    private final String nomeVariavel;
    private final String valor;

    public NoAtribuicao(String nomeVariavel, String valor) {
        this.nomeVariavel = nomeVariavel;
        this.valor = valor;
    }

    public String getNomeVariavel() {
        return nomeVariavel;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Árvore de sintaxe -> Atribuicao [Variável: " + nomeVariavel + ", Valor: " + valor + "]";
    }
}