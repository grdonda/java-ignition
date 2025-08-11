package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;

public class ContaEspecial extends Conta {

    private double chequeEspecial = 1000;

    public ContaEspecial(Pessoa titular, int agencia, int numero, double chequeEspecial) {
        super(titular, agencia, numero);
        this.chequeEspecial = chequeEspecial;
    }

    public double getChequeEspecial() {
        return this.chequeEspecial;
    }

    public void setChequeEspecial(double novoLimite) {
        this.chequeEspecial = novoLimite;
    }

    @Override
    public double getSaldoDisponivel() {
        return getSaldo() + this.chequeEspecial;
    }
}
