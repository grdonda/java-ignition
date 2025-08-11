package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;

public class ContaInvestimento extends Conta {

    public ContaInvestimento(Pessoa pessoa, int agencia, int numero) {
        super(pessoa, agencia, numero);
    }

    public void creditarRendimentos(double percentual) {
        double rendimento = this.getSaldo() * percentual / 100;
        this.depositar(rendimento);
    }
}
