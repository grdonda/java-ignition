package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(Pessoa titular, int agencia, int numero) {
        super(titular, agencia, numero);
    }
}
