package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;

import java.math.BigDecimal;

public class ContaEspecial extends Conta {

    private BigDecimal chequeEspecial = new BigDecimal("1000");

    public ContaEspecial(Pessoa titular, int agencia, int numero, BigDecimal chequeEspecial) {
        super(titular, agencia, numero);
        this.chequeEspecial = chequeEspecial;
    }

    public BigDecimal getChequeEspecial() {
        return this.chequeEspecial;
    }

    public void setChequeEspecial(BigDecimal novoLimite) {
        this.chequeEspecial = novoLimite;
    }

    @Override
    public BigDecimal getSaldoDisponivel() {
        return getSaldo().add(this.chequeEspecial);
    }
}
