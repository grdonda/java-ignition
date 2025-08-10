package br.com.grdonda.poo.banco.interfaces;

import br.com.grdonda.poo.banco.abstratas.Conta;

public interface DocumentoEstornavel {

    double getValorTotal();

    boolean estaPago();

    void estornarPagamento(DocumentoEstornavel documento, Conta conta);
}
