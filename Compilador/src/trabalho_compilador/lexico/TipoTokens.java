package trabalho_compilador.lexico;

public enum TipoTokens {
    INT, STRING, PRINT,READ, // comando reservados
    ATRIBUICAO, VIRGULA,PONTO_VIRGULA,ABRE_P,FECHA_P,ABRE_CHAVE, FECHA_CHAVE,MULTIPLICACAO,SOMA,MENOS, PRODUTO,DIVISAO,// simbolos e operadores
    VARIAVEL,NUMERO,TEXTO, // usuario inventou ou digitou
    IF,ELSE,WHILE,BOOLEAN,
    IGUAL,MENORQUE,MAIORQUE,DIFERENTE,
    TRUE,FALSE,
    FIM, // fim do arquivo
}
// usamos enum para garantir com o java que apenas esses tokens sejam validos, mais segurança
