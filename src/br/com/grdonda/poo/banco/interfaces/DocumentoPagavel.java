package br.com.grdonda.poo.banco.interfaces;

public interface DocumentoPagavel {

    double getValorTotal();

    boolean estaPago();

    void quitarPagamento();
}
