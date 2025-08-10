package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.interfaces.DocumentoPagavel;

public class Holerite implements DocumentoPagavel {

    private Pessoa funcionario;
    private ContaCorrente contaCorrente;
    boolean estaPago = false;
    double valorHora;
    int horasTrabalhadas;

    public Holerite(Pessoa funcionario, ContaCorrente contaCorrente, double valorHora, int horasTrabalhadas) {
        this.funcionario = funcionario;
        this.contaCorrente = contaCorrente;
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getTotalValorHorasTrabalhadas() {
        return this.valorHora *  this.horasTrabalhadas;
    }

    @Override
    public double getValorTotal() {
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
