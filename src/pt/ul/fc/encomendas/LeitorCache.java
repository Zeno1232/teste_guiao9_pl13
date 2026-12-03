package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class LeitorCache {

    public static void enviarSaldo() {
        System.out.println("A enviar saldo");
    }

    public static void converterRegisto() {
        System.out.println("A converter registo");
        ordenarSessao();
        GestorContrato.converterEntrega();
        // TODO: ainda falta passar modoRapido = true aqui
        LeitorRegisto.guardarCambio(true);
        LeitorRegisto.processarTransportadora();
        LeitorRegisto.contarMensagem();
        LeitorRegisto.indexarUtilizador();
        LeitorRegisto.carregarLote();
    }

    public static void ordenarSessao() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A ordenar sessão");
    }
}
