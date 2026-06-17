package trabalho_compilador.semantico;

import trabalho_compilador.sintatico.Comando;
import trabalho_compilador.sintatico.NoAtribuicao;
import trabalho_compilador.sintatico.NoDeclaracao;
import java.util.List;

public class GeradorCodigo {

    public void gerar(List<Comando> comandos) {
        System.out.println("\n# ---------- CÓDIGO ASSEMBLY MIPS GERADO ----------");
        System.out.println(".data");

        // 1. Reserva espaço de memória para cada variável declarada
        for (Comando cmd : comandos) {
            if (cmd instanceof NoDeclaracao) {
                NoDeclaracao dec = (NoDeclaracao) cmd;
                if (dec.getTipo().equals("int")) {
                    System.out.println("    " + dec.getNomeVariavel() + ": .word 0");
                } else {
                    System.out.println("    " + dec.getNomeVariavel() + ": .space 256");
                }
            }
        }

        System.out.println("\n.text");
        System.out.println(".globl main");
        System.out.println("main:");

        // 2. Gera as instruções reais de atribuição
        for (Comando cmd : comandos) {
            if (cmd instanceof NoAtribuicao) {
                NoAtribuicao atr = (NoAtribuicao) cmd;

                // Se for um número puro ou valor estático único (sem espaços de operação)
                if (!atr.getValor().contains(" ")) {
                    System.out.println("    li $t0, " + atr.getValor());
                    System.out.println("    sw $t0, " + atr.getNomeVariavel());
                } else {
                    // Caso seja uma expressão que sobrou para o MIPS calcular em tempo de execução
                    System.out.println("    # Expressão complexa detectada: " + atr.getValor());
                    System.out.println("    # (Implementar carregamento de registradores aqui)");
                }
            }
        }
        // Finaliza o programa de forma limpa no MIPS
        System.out.println("\n    li $v0, 10");
        System.out.println("    syscall");
        System.out.println("# --------------------------------------------------");
    }
}