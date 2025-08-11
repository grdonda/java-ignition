package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.exceptions.OperacoesException;
import br.com.grdonda.poo.banco.interfaces.DocumentoEstornavel;
import br.com.grdonda.poo.banco.interfaces.DocumentoPagavel;

import java.math.BigDecimal;

public class Boleto implements DocumentoPagavel, DocumentoEstornavel {

    private final Pessoa pessoa;
    private final BigDecimal valor;
    private boolean estaPago = false;

    public Boleto(Pessoa pessoa, BigDecimal valor) {
        this.pessoa = pessoa;
        this.valor = valor;
    }

    @Override
    public BigDecimal getValorTotal() {
        return this.valor;
    }

    @Override
    public boolean estaPago() {
        return this.estaPago;
    }

    @Override
    public void quitarPagamento() {
        this.estaPago = true;
    }

    @Override
    public void estornarPagamento(DocumentoEstornavel documento, Conta conta) {
        if (!documento.estaPago()) {
            throw new OperacoesException("O documento não está pago!");
        }
        conta.depositar(documento.getValorTotal());
    }
}
