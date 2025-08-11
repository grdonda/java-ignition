package br.com.grdonda.poo.banco.interfaces;

public interface DocumentoPagavel {

    double getValorTotal();

    boolean estaPago();

    void quitarPagamento();

    default void imprimirDados() {
        System.out.println("\n\nDocumento");
        System.out.println("--------------------------------------");
        System.out.printf("Valor doc:   %.2f%n", getValorTotal());
        System.out.printf("Pago:        %s%n", estaPago());
    }
}
