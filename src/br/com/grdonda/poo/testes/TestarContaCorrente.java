package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.factory.PessoaFactory;
import br.com.grdonda.poo.banco.model.ContaCorrente;

import java.math.BigDecimal;

public class TestarContaCorrente {

    public static void main(String[] args) {
        Pessoa titular = PessoaFactory.criarPessoa("123.456.278-99", "Giovanni Donda", 41);

        Conta contaCC = new ContaCorrente(titular, 1234, 56789); // normal

        contaCC.depositar(new BigDecimal("10000"));

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaCC);
    }
}
