package trabalho_compilador.sintatico;

public abstract class Comando { // classe abstrata
    // ela vai ser boa mesmo para la na List < Comando > ast a gente conseguir
    // nós de tipos diferentes em linhas diferentes, pode ter um comando na primeira linha, uma
    // atribuição na segunda e a superclasse eh bom pra isso
    // ou seja, essa classe aqui é BASE para nosso polimorfismo da arvore de sintaxe abstrata (ast)
    // fazendo com que o Parser armazene diferentes tipos de nós (declarações como disse, prints e etc)

    @Override
    public abstract String toString();
}