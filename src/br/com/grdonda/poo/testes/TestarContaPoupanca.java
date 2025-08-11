package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.factory.PessoaFactory;
import br.com.grdonda.poo.banco.model.ContaPoupanca;

public class TestarContaPoupanca {

    public static void main(String[] args) {
        Pessoa titular = PessoaFactory.criarPessoa("123.456.78-99", "Giovanni Donda", 41);

        Conta contaPP = new ContaPoupanca(titular, 1324, 56789);

        contaPP.depositar(1_000);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaPP);
    }
}
