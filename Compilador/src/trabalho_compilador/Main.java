package trabalho_compilador;

import trabalho_compilador.lexico.Scanner;
import trabalho_compilador.lexico.Token;
import trabalho_compilador.sintatico.*;
import trabalho_compilador.semantico.*; // 🆕 Import do semântico

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("""
                    =====================================================================
                    |                      REGRAS RÁPIDAS DA LINGUAGEM                  |
                    =====================================================================
                    | - Criar variável:  int x ;  OU  string s ;  OU  boolean b ;       |
                    | - Atribuição:      x = 20 ;  OU  b = true ;                       |
                    | - Operação Lógica: b = x > 10 ;                                   |
                    | - Mostrar na tela: print x ;                                      |
                    | - Condicional:     if ( x > 10 ) { print x ; } else { x = 0 ; }   |
                    | - Laço Repetição:  while ( x < 5 ) { x = x + 1 ; }                |
                    |                                                                   |
                    | ATENÇÃO: É obrigatório separar TODOS os tokens por espaços e      |
                    | terminar comandos simples com ponto e vírgula (;).                |
                    =====================================================================
                """);


        java.util.Scanner teclado = new java.util.Scanner(System.in);
        System.out.print("💻 Digite seu código na linguagem Duda e pressione Enter:\n> ");

        // Captura o que você digitar no terminal na hora que rodar!
        String codigoDeTeste = teclado.nextLine();


        // --- 1.ANÁLISE LÉXICA ---
        System.out.println("--- 1. EXECUTANDO ANÁLISE LÉXICA ---");
        Scanner scanner = new Scanner(codigoDeTeste);
        List<Token> tokens = scanner.scan(); // aqui ta la em scanner, ela ta escaneando uma por uma
        System.out.println("Tokens gerados com sucesso!");

        // --- 2. ANÁLISE SINTÁTICA ---
        System.out.println("\n--- 2. EXECUTANDO ANÁLISE SINTÁTICA ---");
        Parser parser = new Parser(tokens);
        List<Comando> ast = parser.parse();

        // --- RESULTADO DA ÁRVORE SINTÁTICA ---
        System.out.println("\n--- RESULTADO DA ÁRVORE SINTÁTICA ---");
        for (Comando cmd : ast) {
            System.out.println(cmd);
        }

        //  --- 2.D GERAÇÃO DE CÓDIGO INTERMEDIÁRIO (TAC) ---
        System.out.println("\n--- 2.D EXECUTANDO GERAÇÃO DE CÓDIGO INTERMEDIÁRIO (TAC) ---");
        trabalho_compilador.sintatico.GeradorTAC geradorTAC = new trabalho_compilador.sintatico.GeradorTAC();
        List<String> codigoTAC = geradorTAC.gerar(ast);

        for (String linhaTAC : codigoTAC) {
            System.out.println(linhaTAC);
        }

    // --- 3. GERAÇÃO DE CÓDIGO FINAL (MIPS) ---
        System.out.println("\n--- 3. EXECUTANDO GERAÇÃO DE CÓDIGO FINAL (MIPS) ---");
        GeradorCodigo geradorMIPS = new GeradorCodigo();
        geradorMIPS.gerar(ast);
    }
}