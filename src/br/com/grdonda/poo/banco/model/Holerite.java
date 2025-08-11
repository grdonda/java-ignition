package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.interfaces.DocumentoPagavel;

import java.math.BigDecimal;

public class Holerite implements DocumentoPagavel {

    private final Pessoa funcionario;
    private final ContaCorrente contaCorrente;
    boolean estaPago = false;
    BigDecimal valorHora;
    int horasTrabalhadas;

    public Holerite(Pessoa funcionario, ContaCorrente contaCorrente, BigDecimal valorHora, int horasTrabalhadas) {
        this.funcionario = funcionario;
        this.contaCorrente = contaCorrente;
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public BigDecimal getTotalValorHorasTrabalhadas() {
        return this.valorHora.multiply(BigDecimal.valueOf(horasTrabalhadas));
    }

    @Override
    public BigDecimal getValorTotal() {
        return this.getTotalValorHorasTrabalhadas();
    }

    @Override
    public boolean estaPago() {
        return this.estaPago;
    }

    @Override
    public void quitarPagamento() {
        this.estaPago = true;
    }
}
