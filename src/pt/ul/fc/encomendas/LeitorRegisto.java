package pt.ul.fc.encomendas;

import pt.ul.fc.armazem.CoordenadorConfiguracao;

/** Funções do módulo encomendas. */
public class LeitorRegisto {

    public static void guardarCambio() {
        // sem argumentos, corre em modo lento, usado só durante o
        // desenvolvimento. Em produção é preciso passar true.
        guardarCambio(true);
    }

    public static void guardarCambio(boolean modoRapido) {
        System.out.println("A guardar câmbio");
        if (!modoRapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void processarTransportadora() {
        System.out.println("A processar transportadora");
    }

    public static void contarMensagem() {
        System.out.println("A contar mensagem");
    }

    public static void indexarUtilizador() {
        System.out.println("A indexar utilizador");
    }

    public static void carregarLote() {
        System.out.println("A carregar lote");
        CoordenadorConfiguracao.prepararRecibo();
    }
}
