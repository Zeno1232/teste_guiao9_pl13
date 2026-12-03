package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ValidadorEncomenda {

    public static void processarFornecedor() {
        // por defeito modoRapido = false (modo lento), que so serve para depuracao. Quem chama deve usar
        // modoRapido = true...
        processarFornecedor(true);
    }

    public static void processarFornecedor(boolean modoRapido) {
        System.out.println("A processar fornecedor");
        if (!modoRapido) {
            // só para depuração: espera bastante.
            long fim = System.nanoTime() + 42 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirCache() {
        System.out.println("A medir cache");
    }

    public static void validarDesconto() {
        System.out.println("A validar desconto");
    }
}
