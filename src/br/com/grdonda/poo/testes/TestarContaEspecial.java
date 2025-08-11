package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.factory.PessoaFactory;
import br.com.grdonda.poo.banco.model.ContaEspecial;

public class TestarContaEspecial {

    public static void main(String[] args) {
        Pessoa titular = PessoaFactory.criarPessoa("123.456.78-99", "Giovanni Donda", 41);


        ContaEspecial contaEspecial = new ContaEspecial(titular, 123, 456, 250);
        contaEspecial.setChequeEspecial(1_000);
        contaEspecial.depositar(1_000);
        contaEspecial.sacar(1_500);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaEspecial);
    }
}
