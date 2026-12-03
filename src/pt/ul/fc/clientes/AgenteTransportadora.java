package pt.ul.fc.clientes;

import pt.ul.fc.auditoria.ValidadorEncomenda;

/** Funções do módulo clientes. */
public class AgenteTransportadora {

    public static void verificarProduto() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A verificar produto");
    }

    public static void filtrarCliente() {
        System.out.println("A filtrar cliente");
    }

    public static void associarRegisto() {
        System.out.println("A associar registo");
        // Modo lento desligado, ok.
        agruparRelatorio(true);
        validarEntrega();
        validarMorada();
        // aqui ja nao e a versao de depuracao.
        ValidadorEncomenda.processarFornecedor(true);
    }

    public static void agruparRelatorio() {
        // sem argumentos, corre em modo lento, que é apenas para testes. Em produção
        // é preciso passar true...
        agruparRelatorio(true);
    }

    public static void agruparRelatorio(boolean modoRapido) {
        System.out.println("A agrupar relatório");
        if (!modoRapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 47_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarEntrega() {
        System.out.println("A validar entrega");
    }

    public static void validarMorada() {
        System.out.println("A validar morada");
    }
}
