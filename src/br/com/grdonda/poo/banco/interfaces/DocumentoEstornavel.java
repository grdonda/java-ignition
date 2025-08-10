package br.com.grdonda.poo.banco.interfaces;

import br.com.grdonda.poo.banco.abstratas.Conta;

public interface DocumentoEstornavel extends DocumentoPagavel {
    void estornarPagamento(DocumentoEstornavel documento, Conta conta);
}
