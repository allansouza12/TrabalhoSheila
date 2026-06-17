package trabalho_compilador.sintatico;

import java.util.ArrayList;
import java.util.List;

public class GeradorTAC {
    private int contadorTemporarias = 0;
    private int contadorLabels = 0;

    private String novaTemporaria() { return "t" + (contadorTemporarias++); }
    private String novoLabel() { return "L" + (contadorLabels++); }

    public List<String> gerar(List<Comando> comandos) {
        List<String> codigoTAC = new ArrayList<>();
        for (Comando cmd : comandos) {
            gerarComando(cmd, codigoTAC);
        }
        return codigoTAC;
    }

    private void gerarComando(Comando cmd, List<String> codigoTAC) {
        if (cmd instanceof NoDeclaracao) {
            NoDeclaracao dec = (NoDeclaracao) cmd;
            codigoTAC.add("decl " + dec.getNomeVariavel());
        }
        else if (cmd instanceof NoAtribuicao) {
            NoAtribuicao atr = (NoAtribuicao) cmd;
            String valor = atr.getValor();
            String[] partes = valor.split(" ");

            // Se for uma conta (ex: 10 * 5), joga pra uma variável temporária antes
            if (partes.length == 3) {
                String temp = novaTemporaria();
                codigoTAC.add(temp + " = " + partes[0] + " " + partes[1] + " " + partes[2]);
                codigoTAC.add(atr.getNomeVariavel() + " = " + temp);
            } else {
                codigoTAC.add(atr.getNomeVariavel() + " = " + valor);
            }
        }
        else if (cmd instanceof NoPrint) {
            NoPrint prt = (NoPrint) cmd;
            codigoTAC.add("print " + prt.getNomeVariavel());
        }
        else if (cmd instanceof NoIf) {
            NoIf nIf = (NoIf) cmd;
            String labelTrue = novoLabel();
            String labelEnd = novoLabel();

            codigoTAC.add("if_true -> goto " + labelTrue);
            codigoTAC.add("goto " + labelEnd);
            codigoTAC.add(labelTrue + ":");
            codigoTAC.add("    # Bloco IF executado");
            codigoTAC.add(labelEnd + ":");
        }
    }
}