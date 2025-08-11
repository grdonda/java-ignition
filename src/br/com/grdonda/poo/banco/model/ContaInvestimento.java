package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ContaInvestimento extends Conta {

    public ContaInvestimento(Pessoa pessoa, int agencia, int numero) {
        super(pessoa, agencia, numero);
    }

    public void creditarRendimentos(BigDecimal percentual) {
        BigDecimal rendimento = this.getSaldo()
                .multiply(percentual)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_EVEN);
        this.depositar(rendimento);
    }
}
