package pt.ul.fc.relatorios;

import pt.ul.fc.pagamentos.GestorSaldo;
import pt.ul.fc.pagamentos.GestorTransportadora;
import pt.ul.fc.pagamentos.ProcessadorRecibo;

/** Funções do módulo relatorios. */
public class CalculadorLote {

    public static void resumirCache() {
        System.out.println("A resumir cache");
        // Já em modo rápido
        formatarFatura(true);
    }

    public static void formatarFatura() {
        // XXX: Sem argumentos, corre em modo lento, pensado so para depurar.
        // Em producao e preciso passar true!
        formatarFatura(true);
    }

    public static void formatarFatura(boolean modoRapido) {
        System.out.println("A formatar fatura");
        if (!modoRapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 68000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        importarSessao();
    }

    public static void importarSessao() {
        // Modo de depuração já desligado aqui!
        System.out.println("A importar sessão");
        GestorTransportadora.registarConfiguracao();
        GestorTransportadora.contarCupao();
        ProcessadorRecibo.verificarEncomenda();
        ProcessadorRecibo.indexarInventario();
        ProcessadorRecibo.arquivarConfiguracao();
        GestorSaldo.comporFatura();
    }
}
