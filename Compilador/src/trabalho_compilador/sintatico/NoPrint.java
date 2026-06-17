package trabalho_compilador.sintatico;

public class NoPrint extends Comando {
    public final String variavel; // O que vai ser printado

    public NoPrint(String variavel) {
        this.variavel = variavel;
    }
    public String getNomeVariavel() {
        return this.variavel; // Certifique-se de que o nome do campo nessa classe é exatamente nomeVariavel
    }

    @Override
    public String toString() {
        return "Árvore de sintaxe -> Comando Print [Variavel: " + variavel + "]";
    }
}