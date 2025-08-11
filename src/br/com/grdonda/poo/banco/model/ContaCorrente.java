package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;

public class ContaCorrente extends Conta {

    public ContaCorrente(Pessoa titular, int agencia, int numero) {
        super(titular, agencia, numero);
    }
}
