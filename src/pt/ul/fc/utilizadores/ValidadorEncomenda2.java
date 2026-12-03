package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ValidadorEncomenda2 {

    public static void carregarSaldo() {
        System.out.println("A carregar saldo");
    }

    public static void resumirCupao() {
        System.out.println("A resumir cupão");
    }

    public static void atualizarCupao() {
        System.out.println("A atualizar cupão");
    }

    public static void ordenarEntrega() {
        System.out.println("A ordenar entrega");
        // Esta pausa serve apenas para imitar um cálculo demorado. Deve ser
        // retirada antes de publicar o código. Senão o programa fica muito
        // lento
       // long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
        //while (System.nanoTime() < fim) {
            // espera ativa
       // }
        medirCambio();
    }

    public static void medirCambio() {
        System.out.println("A medir câmbio");
    }
}
