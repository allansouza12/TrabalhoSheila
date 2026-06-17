package trabalho_compilador.lexico;

// construimos uma classe so pra definir o tipo, lexema (texto)  e a linha que o token se encontra

public class Token {
    public final TipoTokens tipo;
    public final String lexema;
    public final int linha;


    public  Token(TipoTokens tipo, String lexema, int linha){
        this.lexema = lexema;
        this.linha = linha;
        this.tipo = tipo;
    }

    @Override
    public  String toString(){
        return "Token do tipo : " + tipo + " | Texto: " + lexema + " e na linha: " + linha;

    }
}
