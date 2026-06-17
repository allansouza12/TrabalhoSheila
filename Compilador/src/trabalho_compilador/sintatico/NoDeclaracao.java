package trabalho_compilador.sintatico;

public class NoDeclaracao extends Comando {
    private final String tipo;
    private final String nomeVariavel;

    public NoDeclaracao(String tipo, String nomeVariavel) {
        this.tipo = tipo;
        this.nomeVariavel = nomeVariavel;
    }

    // get padrao
    public String getTipo() {
        return tipo;
    }

    public String getNomeVariavel() {
        return nomeVariavel;
    }



    @Override
    public String toString() {
        return "Árvore de sintaxe -> Declaracao [Tipo: " + tipo + ", Variavel: " + nomeVariavel + "]";
    }


}