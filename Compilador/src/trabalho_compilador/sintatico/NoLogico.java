package trabalho_compilador.sintatico;

public class NoLogico extends Comando {
    private final String esquerda;
    private final String operador;
    private final String direita;

    public NoLogico(String esquerda, String operador, String direita) {
        this.esquerda = esquerda;
        this.operador = operador;
        this.direita = direita;
    }

    public String getEsquerda() { return esquerda; }
    public String getOperador() { return operador; }
    public String getDireita() { return direita; }

    @Override
    public String toString() {
        return "NoLogico [Expressão: " + esquerda + " " + operador + " " + direita + "]";
    }
}