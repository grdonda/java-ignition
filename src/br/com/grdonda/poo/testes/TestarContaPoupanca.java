package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.factory.PessoaFactory;
import br.com.grdonda.poo.banco.model.ContaPoupanca;

import java.math.BigDecimal;

public class TestarContaPoupanca {

    public static void main(String[] args) {
        Pessoa titular = PessoaFactory.criarPessoa("123.456.718-99", "Giovanni Donda", 41);

        Conta contaPP = new ContaPoupanca(titular, 1324, 56789);

        contaPP.depositar(new BigDecimal("1000"));

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaPP);
    }
}
